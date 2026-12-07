package com.example.data.collector

import android.app.ActivityManager
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import android.os.Build
import android.os.Environment
import android.os.PowerManager
import android.os.Process
import android.os.StatFs
import android.os.SystemClock
import com.example.R
import com.example.data.model.SampleTimes
import com.example.data.model.AndroidSystemInfo
import com.example.data.model.BatterySnapshot
import com.example.data.model.validUsagePair
import com.example.data.model.BenchmarkResult
import com.example.data.model.CpuCoreInfo
import com.example.data.model.CpuSnapshot
import com.example.data.model.DiagnosticCheckItem
import com.example.data.model.DiagnosticReport
import com.example.data.model.DiagnosticStatus
import com.example.data.model.GpuInfo
import com.example.data.model.ProcessRamInfo
import com.example.data.model.RamSnapshot
import com.example.data.model.StorageSnapshot
import com.example.data.model.StorageCapacitySample
import com.example.data.model.MetricAvailability
import com.example.data.model.MetricInstance
import com.example.data.model.MetricQuantity
import com.example.data.model.MetricReading
import com.example.data.model.MetricSampleTime
import com.example.data.model.MetricSource
import com.example.data.model.MetricQuality
import com.example.data.model.reusableStorageVolume
import com.example.data.model.StorageVolumeInfo
import com.example.data.model.SystemOverviewState
import com.example.data.model.TelemetryScope
import com.example.data.model.TelemetrySubsystem
import com.example.data.model.MetricIssue
import kotlinx.coroutines.CancellationException
import com.example.data.model.ThermalSnapshot
import com.example.data.model.ThermalZoneReading
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.security.MessageDigest
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.roundToInt

class SystemTelemetryRepository(private val context: Context) {

    private val appContext = context.applicationContext
    private val collectMutex = Mutex()
    // Internal test seam to exercise cancellation after real collectors have run.
    @Volatile internal var beforePublicationForTest: (() -> Unit)? = null

    private val activityManager: ActivityManager? by lazy {
        appContext.getSystemService(Context.ACTIVITY_SERVICE) as? ActivityManager
    }
    private val batteryManager: BatteryManager? by lazy {
        appContext.getSystemService(Context.BATTERY_SERVICE) as? BatteryManager
    }
    private val powerManager: PowerManager? by lazy {
        appContext.getSystemService(Context.POWER_SERVICE) as? PowerManager
    }
    private val batteryIntentFilter = IntentFilter(Intent.ACTION_BATTERY_CHANGED)

    private var prevCpuTicks: CpuTickSample? = null
    private var prevProcessCpuMs: Long = -1L
    private var prevWallMs: Long = -1L
    private var prevProcessCount: Int = 0

    private val ramHistoryBuffer = ArrayDeque<Float>(MAX_HISTORY)
    private val cpuHistoryBuffer = ArrayDeque<Float>(MAX_HISTORY)
    private var lastRamHistoryList: List<Float> = emptyList()
    private var lastCpuHistoryList: List<Float> = emptyList()

    // Cached static hardware/OS properties to eliminate repeated I/O on every refresh
    @Volatile
    private var cachedStaticSystemInfo: AndroidSystemInfo? = null
    @Volatile
    private var cachedStaticCpuMetadata: StaticCpuMetadata? = null
    @Volatile
    private var cachedGpuInfo: GpuInfo? = null
    @Volatile
    private var cachedPrimaryThermalZoneFile: File? = null
    @Volatile
    private var cachedPrimaryThermalZoneType: String? = null
    @Volatile
    private var cachedThermalZoneEntries: List<Pair<String, File>>? = null
    @Volatile
    private var thermalZoneProbeDone: Boolean = false
    private var lastThermalProbeAtMs: Long? = null

    private var lastRamDetails: RamSnapshot? = null
    private var lastRamDetailsAtMs: Long? = null
    private var lastCoresSnapshot: List<CpuCoreInfo> = emptyList()
    private var lastCoresAtMs: Long? = null
    private var lastPrimaryStorage: StorageCapacitySample? = null
    // Secondary volume scans are independent of /data refreshes.
    private var lastSecondaryStorage: List<StorageVolumeInfo> = emptyList()
    private var lastSecondaryStorageAtMs: Long? = null
    private var lastThermalZones: List<TimedThermalZone> = emptyList()
    private var lastFullThermalScanAtMs: Long? = null
    private var lastThermalHeadroom: TimedHeadroom? = null
    private var lastThermalHeadroomAttemptAtMs: Long? = null

    /** Dynamic values modified under collectMutex. Static GPU warm-up is intentionally separate. */
    private data class DynamicCacheCheckpoint(
        val prevCpuTicks: CpuTickSample?, val prevProcessCpuMs: Long, val prevWallMs: Long, val prevProcessCount: Int,
        val staticSystem: AndroidSystemInfo?, val staticCpu: StaticCpuMetadata?,
        val primaryZoneFile: File?, val primaryZoneType: String?,
        val thermalZoneEntries: List<Pair<String, File>>?, val thermalProbeDone: Boolean,
        val thermalProbeAt: Long?,
        val ramDetails: RamSnapshot?, val ramDetailsAt: Long?,
        val cores: List<CpuCoreInfo>, val coresAt: Long?,
        val primaryStorage: StorageCapacitySample?, val secondaryStorage: List<StorageVolumeInfo>,
        val secondaryStorageAt: Long?, val zones: List<TimedThermalZone>, val fullThermalScanAt: Long?,
        val headroom: TimedHeadroom?, val headroomAttemptAt: Long?,
        val ramHistory: List<Float>, val cpuHistory: List<Float>,
        val lastRamHistory: List<Float>, val lastCpuHistory: List<Float>
    )

    private fun captureDynamicCache() = DynamicCacheCheckpoint(
        prevCpuTicks, prevProcessCpuMs, prevWallMs, prevProcessCount,
        cachedStaticSystemInfo, cachedStaticCpuMetadata, cachedPrimaryThermalZoneFile,
        cachedPrimaryThermalZoneType, cachedThermalZoneEntries, thermalZoneProbeDone, lastThermalProbeAtMs,
        lastRamDetails, lastRamDetailsAtMs, lastCoresSnapshot, lastCoresAtMs,
        lastPrimaryStorage, lastSecondaryStorage, lastSecondaryStorageAtMs,
        lastThermalZones, lastFullThermalScanAtMs, lastThermalHeadroom, lastThermalHeadroomAttemptAtMs,
        ramHistoryBuffer.toList(), cpuHistoryBuffer.toList(), lastRamHistoryList, lastCpuHistoryList
    )

    private fun restoreDynamicCache(before: DynamicCacheCheckpoint) {
        prevCpuTicks = before.prevCpuTicks
        prevProcessCpuMs = before.prevProcessCpuMs; prevWallMs = before.prevWallMs; prevProcessCount = before.prevProcessCount
        cachedStaticSystemInfo = before.staticSystem; cachedStaticCpuMetadata = before.staticCpu
        cachedPrimaryThermalZoneFile = before.primaryZoneFile; cachedPrimaryThermalZoneType = before.primaryZoneType
        cachedThermalZoneEntries = before.thermalZoneEntries; thermalZoneProbeDone = before.thermalProbeDone
        lastThermalProbeAtMs = before.thermalProbeAt
        lastRamDetails = before.ramDetails; lastRamDetailsAtMs = before.ramDetailsAt
        lastCoresSnapshot = before.cores; lastCoresAtMs = before.coresAt
        lastPrimaryStorage = before.primaryStorage; lastSecondaryStorage = before.secondaryStorage
        lastSecondaryStorageAtMs = before.secondaryStorageAt
        lastThermalZones = before.zones; lastFullThermalScanAtMs = before.fullThermalScanAt
        lastThermalHeadroom = headroomAfterCancellation(before.headroom, before.headroomAttemptAt,
            lastThermalHeadroomAttemptAtMs)
        ramHistoryBuffer.clear(); ramHistoryBuffer.addAll(before.ramHistory)
        cpuHistoryBuffer.clear(); cpuHistoryBuffer.addAll(before.cpuHistory)
        lastRamHistoryList = before.lastRamHistory; lastCpuHistoryList = before.lastCpuHistory
        // Do not roll back lastThermalHeadroomAttemptAtMs: the OS call already occurred.
    }

    private data class StaticCpuMetadata(
        val modelName: String,
        val hardware: String,
        val architecture: String,
        val supportedAbis: List<String>,
        val coreCount: Int
    )

    suspend fun warmUpGpuMetadata(): GpuInfo = withContext(Dispatchers.IO) {
        cachedGpuInfo?.let { return@withContext it }
        GpuInfoCollector.getGpuInfo().also { if (it.available) cachedGpuInfo = it }
    }

    suspend fun collectSnapshot(
        scope: TelemetryScope = TelemetryScope.OVERVIEW,
        forceRefresh: Boolean = false,
        includeGpu: Boolean = (scope == TelemetryScope.CPU || scope == TelemetryScope.DIAGNOSTICS)
    ): SystemOverviewState = withContext(Dispatchers.IO) {
        collectMutex.withLock {
            rollbackOnCancellation(::captureDynamicCache, ::restoreDynamicCache) {
            val nowMs = SystemClock.elapsedRealtime()
            val includeRamDetails = scope == TelemetryScope.RAM || scope == TelemetryScope.DIAGNOSTICS
            val includeCoreFreqs = scope == TelemetryScope.CPU || scope == TelemetryScope.DIAGNOSTICS
            val includeAllStorage = scope == TelemetryScope.STORAGE || scope == TelemetryScope.DIAGNOSTICS
            val includeAllThermal = scope == TelemetryScope.BATTERY || scope == TelemetryScope.DIAGNOSTICS

            val (ramOutcome, cpuOutcome, storageOutcome, battAndThermal) = coroutineScope {
                val ramDeferred = async {
                    collectIsolated { collectRamSnapshot(includeRamDetails, nowMs, forceRefresh) }
                }
                val cpuDeferred = async {
                    collectIsolated { collectCpuSnapshot(includeCoreFreqs, includeGpu, nowMs, forceRefresh) }
                }
                val storageDeferred = async {
                    collectIsolated { collectStorageSnapshot(includeAllStorage, nowMs, forceRefresh) }
                }
                val battThermalDeferred = async {
                    val battery = collectIsolated { collectBatterySnapshot() }
                    val thermal = collectIsolated {
                        collectThermalSnapshot(
                            batteryTemp = battery.valueOrNull()?.temperatureCelsius,
                            scanAllZones = includeAllThermal,
                            nowMs = nowMs,
                            forceRefresh = forceRefresh
                        )
                    }
                    battery to thermal
                }
                QuadResult(ramDeferred.await(), cpuDeferred.await(), storageDeferred.await(), battThermalDeferred.await())
            }

            val (batteryOutcome, thermalOutcome) = battAndThermal
            val systemOutcome = collectIsolated { getOrBuildSystemInfo(nowMs) }
            val publicationTimeMs = SystemClock.elapsedRealtime()
            val collectedRam = ramOutcome.valueOrNull() ?: RamSnapshot()
            val ram = if (includeRamDetails) ramDetailsAtPublication(
                collectedRam, lastRamDetailsAtMs, publicationTimeMs, RAM_DETAILS_CACHE_TTL_MS
            ) else collectedRam
            val cpu = cpuAtPublication(cpuOutcome.valueOrNull() ?: CpuSnapshot(usageSourceLabel = "Não disponível"),
                lastCoresAtMs, publicationTimeMs, CORE_FREQ_CACHE_TTL_MS)
            val storage = storageAtPublication(storageOutcome.valueOrNull() ?: StorageSnapshot(), publicationTimeMs)
            val battery = batteryOutcome.valueOrNull() ?: BatterySnapshot()
            val thermal = thermalOutcome.valueOrNull()?.let {
                thermalAtPublication(it, lastThermalZones, cachedPrimaryThermalZoneFile?.absolutePath,
                    lastThermalHeadroom, battery.temperatureCelsius, nowMs, publicationTimeMs, THERMAL_FULL_SCAN_TTL_MS)
            } ?: ThermalSnapshot()
            val systemInfo = systemOutcome.valueOrNull() ?: AndroidSystemInfo()
            val collectionIssues = buildMap<TelemetrySubsystem, MetricIssue> {
                listOf(
                    TelemetrySubsystem.RAM to ramOutcome,
                    TelemetrySubsystem.CPU to cpuOutcome,
                    TelemetrySubsystem.STORAGE to storageOutcome,
                    TelemetrySubsystem.BATTERY to batteryOutcome,
                    TelemetrySubsystem.THERMAL to thermalOutcome,
                    TelemetrySubsystem.SYSTEM to systemOutcome
                ).forEach { (subsystem, outcome) ->
                    if (outcome is CollectionOutcome.Failure) put(subsystem, outcome.issue)
                }
            }

            // Transitional contiguous history: never draw a false zero or bridge a missing sample.
            // ET-01.05 will retain timestamped segments and explicit gaps.
            appendContiguousSample(ramHistoryBuffer, ram.usagePercent.takeIf { ram.usageAvailable }, MAX_HISTORY)
            lastRamHistoryList = ramHistoryBuffer.toList()
            appendContiguousSample(cpuHistoryBuffer, cpu.usagePercent.takeIf { cpu.usageSourceLabel == "Kernel /proc/stat" }, MAX_HISTORY)
            lastCpuHistoryList = cpuHistoryBuffer.toList()


            beforePublicationForTest?.invoke()
            SystemOverviewState(
                ram = ram,
                cpu = cpu,
                storage = storage,
                battery = battery,
                thermal = thermal,
                systemInfo = systemInfo,
                ramHistory = lastRamHistoryList,
                cpuHistory = lastCpuHistoryList,
                lastUpdatedMillis = System.currentTimeMillis(),
                collectionIssues = collectionIssues,
                sampleTimes = validThermalZones(lastThermalZones, publicationTimeMs, THERMAL_FULL_SCAN_TTL_MS).let { zones ->
                    SampleTimes(nowMs, lastRamDetailsAtMs, lastCoresAtMs, zones.map { it.sampledAtMs },
                        zones.indexOfFirst { it.key == cachedPrimaryThermalZoneFile?.absolutePath },
                        lastThermalHeadroom?.sampledAtMs)
                }
            ).currentAt(SystemClock.elapsedRealtime())
            }
        }
    }

    private data class QuadResult<A, B, C, D>(
        val first: A,
        val second: B,
        val third: C,
        val fourth: D
    )

    private fun collectRamSnapshot(
        includeDetails: Boolean,
        nowMs: Long,
        forceRefresh: Boolean
    ): RamSnapshot {
        val am = activityManager
        val memInfo = ActivityManager.MemoryInfo()
        am?.getMemoryInfo(memInfo)

        val detailsCurrent = includeDetails && lastRamDetails != null &&
            cacheIsCurrent(lastRamDetailsAtMs, nowMs, RAM_DETAILS_CACHE_TTL_MS, forceRefresh)
        val needFreshDetails = includeDetails && !detailsCurrent

        val frameworkPair = osMemoryCapacity(memInfo.totalMem, memInfo.availMem)?.let { it.totalBytes to it.availableBytes }
        // Never combine total from one source with available memory from another.
        // A valid zero available is not a failed reading.
        val freshProcMem = if (needFreshDetails || frameworkPair == null) parseProcMemInfo() else emptyMap()
        val (pair, procMem) = ramSampleValues(memInfo.totalMem, memInfo.availMem, freshProcMem,
            lastRamDetails?.memInfoDetails.orEmpty(), detailsCurrent, needFreshDetails)
        val total = pair?.first ?: 0L
        val avail = pair?.second ?: 0L
        val used = total - avail
        val percent = if (pair != null) ((used.toDouble() / total.toDouble()) * 100.0).toFloat() else 0f

        var processes = if (detailsCurrent) lastRamDetails?.activeProcesses.orEmpty() else emptyList()
        var processNote = (if (detailsCurrent) lastRamDetails?.processVisibilityNote else null)
            ?: "O Android restringe a leitura da memória de outras aplicações sem privilégios de sistema (API 24+)."

        if (needFreshDetails && am != null) {
            val freshProcesses = mutableListOf<ProcessRamInfo>()
            try {
                val running = am.runningAppProcesses.orEmpty()
                if (running.isNotEmpty()) {
                    val callerUid = Process.myUid()
                    val eligible = running.filter { Build.VERSION.SDK_INT < 29 || it.uid == callerUid }
                    val debugInfos = try {
                        if (eligible.isEmpty()) null else am.getProcessMemoryInfo(eligible.map { it.pid }.toIntArray())
                    } catch (cancelled: CancellationException) {
                        throw cancelled
                    } catch (_: Exception) {
                        null
                    }
                    val measuredByPid = eligible.mapIndexedNotNull { index, proc ->
                        debugInfos?.getOrNull(index)?.totalPss?.let { proc.pid to it }
                    }.toMap()
                    running.forEach { proc ->
                        val raw = measuredByPid[proc.pid]
                        val verified = (proc.uid == callerUid && (proc.pid == Process.myPid() || (raw != null && raw > 0))) ||
                            (Build.VERSION.SDK_INT < 29 && raw != null && raw > 0)
                        val pssKb = visibleProcessPssKb(Build.VERSION.SDK_INT, callerUid, proc.uid, raw, verified)
                        freshProcesses.add(
                            ProcessRamInfo(
                                processName = proc.processName,
                                pid = proc.pid,
                                totalPssKb = pssKb,
                                importanceLabel = mapImportance(proc.importance)
                            )
                        )
                    }
                    processNote = "Processos visíveis: ${freshProcesses.size}. PSS obtido: ${freshProcesses.count { it.totalPssKb != null }}. " +
                        if (Build.VERSION.SDK_INT >= 29) "O Android restringe PSS a processos do próprio UID; N/D não é zero."
                        else "PSS de outros UIDs depende da visibilidade; zero não verificado é N/D."
                }
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
                processNote = "Não foi possível consultar os processos nesta atualização."
            }
            processes = freshProcesses.sortedByDescending { it.totalPssKb ?: 0 }
        }

        val snapshot = RamSnapshot(
            totalBytes = total,
            availableBytes = avail,
            usedBytes = used,
            usagePercent = percent,
            lowMemory = memInfo.lowMemory,
            thresholdBytes = memInfo.threshold,
            memInfoDetails = procMem,
            swapTotalBytes = procMem["SwapTotal"],
            swapFreeBytes = procMem["SwapFree"],
            cachedBytes = procMem["Cached"],
            buffersBytes = procMem["Buffers"],
            activeProcesses = processes,
            processVisibilityNote = processNote,
            usageAvailable = pair != null,
            usageSource = when {
                pair == null -> null
                frameworkPair != null -> MetricSource.ACTIVITY_MANAGER
                else -> MetricSource.PROC_MEMINFO
            }
        )
        if (needFreshDetails) {
            lastRamDetails = snapshot
            lastRamDetailsAtMs = nowMs
        }
        return snapshot
    }

    private fun parseProcMemInfo(): Map<String, Long> {
        val result = linkedMapOf<String, Long>()
        try {
            val file = File("/proc/meminfo")
            if (!file.canRead()) return result
            file.useLines { lines ->
                lines.take(30).forEach { line ->
                    val colonIdx = line.indexOf(':')
                    if (colonIdx > 0) {
                        val key = line.substring(0, colonIdx).trim()
                        val rest = line.substring(colonIdx + 1).trim()
                        val spaceIdx = rest.indexOfFirst { it.isWhitespace() }
                        val numStr = if (spaceIdx > 0) rest.substring(0, spaceIdx) else rest
                        val kb = numStr.toLongOrNull()
                        if (kb != null) {
                            result[key] = kb * 1024L
                        }
                    }
                }
            }
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (_: Exception) {
        }
        return result
    }

    private fun getOrBuildStaticCpuMetadata(): StaticCpuMetadata {
        cachedStaticCpuMetadata?.let { return it }
        val coreCount = Runtime.getRuntime().availableProcessors().coerceAtLeast(1)
        val cpuInfoMap = parseProcCpuInfo()

        val socModel = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            Build.SOC_MODEL.takeIf { it.isNotBlank() && it != Build.UNKNOWN }
        } else null

        val socManufacturer = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            Build.SOC_MANUFACTURER.takeIf { it.isNotBlank() && it != Build.UNKNOWN }
        } else null

        val modelName = listOfNotNull(
            socManufacturer?.let { m -> socModel?.let { "$m $it" } ?: m },
            socModel,
            cpuInfoMap["model name"],
            cpuInfoMap["Processor"],
            cpuInfoMap["Hardware"],
            Build.HARDWARE.takeIf { it.isNotBlank() && it != Build.UNKNOWN }
        ).firstOrNull() ?: "Não disponível"

        val hardware = cpuInfoMap["Hardware"]
            ?: Build.HARDWARE.takeIf { it.isNotBlank() && it != Build.UNKNOWN }
            ?: "Não disponível"

        val abis = Build.SUPPORTED_ABIS?.toList().orEmpty()
        val arch = buildString {
            val osArch = System.getProperty("os.arch").orEmpty()
            if (osArch.isNotBlank()) append(osArch)
            if (abis.isNotEmpty()) {
                if (isNotEmpty()) append(" • ")
                append(abis.first())
            }
        }.ifBlank { "Não disponível" }

        val meta = StaticCpuMetadata(
            modelName = modelName,
            hardware = hardware,
            architecture = arch,
            supportedAbis = abis,
            coreCount = coreCount
        )
        cachedStaticCpuMetadata = meta
        return meta
    }

    private fun collectCpuSnapshot(
        includePerCoreFreqs: Boolean,
        includeGpu: Boolean,
        nowMs: Long,
        forceRefresh: Boolean
    ): CpuSnapshot {
        val meta = getOrBuildStaticCpuMetadata()
        val gpu = if (includeGpu) {
            cachedGpuInfo ?: GpuInfoCollector.getGpuInfo().also { if (it.available) cachedGpuInfo = it }
        } else {
            cachedGpuInfo ?: GpuInfo()
        }

        val coresCurrent = cacheIsCurrent(lastCoresAtMs, nowMs, CORE_FREQ_CACHE_TTL_MS, forceRefresh)
        val needCoreFreqs = lastCoresSnapshot.isEmpty() || (includePerCoreFreqs && !coresCurrent)

        val topology = discoverCpuTopology()
        val cores = if (needCoreFreqs || topology.first != lastCoresSnapshot.map { it.coreIndex }.toSet()) {
            val onlineList = readCpuListFile("/sys/devices/system/cpu/online")
            topology.first.map { idx -> readCpuCoreInfo(idx, onlineList) }.also {
                lastCoresSnapshot = it
                lastCoresAtMs = nowMs
            }
        } else {
            currentCoreSnapshot(lastCoresSnapshot, lastCoresAtMs, nowMs, CORE_FREQ_CACHE_TTL_MS, forceRefresh)
        }

        val global = readGlobalCpuUsage()
        val loads = readLoadAverages()
        val processors = Runtime.getRuntime().availableProcessors().coerceAtLeast(1)
        val own = readOwnCpuUsage(processors)

        return CpuSnapshot(
            modelName = meta.modelName,
            hardware = meta.hardware,
            architecture = meta.architecture,
            supportedAbis = meta.supportedAbis,
            coreCount = processors,
            usagePercent = (global.first as? MetricReading.Available<Float>)?.value,
            usageSourceLabel = global.second,
            cores = cores,
            gpu = gpu,
            globalUsageReading = global.first,
            loadAverageOne = loads[0], loadAverageFive = loads[1], loadAverageFifteen = loads[2],
            processUsageReading = own.first, processWindowMs = own.second,
            processProcessorCount = processors, topologySourceLabel = topology.second
        )
    }

    private fun parseProcCpuInfo(): Map<String, String> {
        val map = linkedMapOf<String, String>()
        try {
            val file = File("/proc/cpuinfo")
            if (!file.canRead()) return map
            file.useLines { lines ->
                lines.take(80).forEach { line ->
                    val idx = line.indexOf(':')
                    if (idx > 0) {
                        val key = line.substring(0, idx).trim()
                        val value = line.substring(idx + 1).trim()
                        if (value.isNotEmpty() && !map.containsKey(key)) {
                            map[key] = value
                        }
                    }
                }
            }
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (_: Exception) {
        }
        return map
    }

    private fun readCpuListFile(path: String): Set<Int>? = try {
        File(path).bufferedReader().use { it.readLine() }?.let { parseCpuList(it) }
    } catch (cancelled: CancellationException) { throw cancelled }
      catch (_: Exception) { null }

    private fun discoverCpuTopology(): Pair<Set<Int>, String> {
        val root = "/sys/devices/system/cpu"
        readCpuListFile("$root/present")?.let { return it to "sysfs present" }
        val discovered = try {
            File(root).listFiles()?.mapNotNull { file ->
                Regex("cpu([0-9]+)").matchEntire(file.name)?.groupValues?.get(1)
                    ?.toIntOrNull()?.takeIf { it in 0..4095 }
            }?.toSortedSet().orEmpty()
        } catch (cancelled: CancellationException) { throw cancelled }
          catch (_: Exception) { emptySet() }
        if (discovered.isNotEmpty()) return discovered to "Diretórios CPU sysfs"
        readCpuListFile("$root/online")?.let { return it to "sysfs online (lista parcial)" }
        return emptySet<Int>() to "Topologia indisponível"
    }

    private fun readCpuCoreInfo(index: Int, onlineList: Set<Int>?): CpuCoreInfo {
        val base = "/sys/devices/system/cpu/cpu$index"
        val online = cpuOnlineState(index, onlineList, readLongFromFile("$base/online"))
        val cur = if (online == CpuOnlineState.OFFLINE) null
            else readLongFromFile("$base/cpufreq/scaling_cur_freq")?.takeIf { it > 0 }
        val min = readLongFromFile("$base/cpufreq/cpuinfo_min_freq")?.takeIf { it > 0 }
        val max = readLongFromFile("$base/cpufreq/cpuinfo_max_freq")?.takeIf { it > 0 }
        return CpuCoreInfo(index, cur, min, max,
            online == CpuOnlineState.ONLINE, online != CpuOnlineState.UNKNOWN)
    }

    private fun cpuSampleTime() = MetricSampleTime(SystemClock.elapsedRealtime(), System.currentTimeMillis())
    private fun cpuMissing(quantity: MetricQuantity, source: MetricSource, time: MetricSampleTime,
                           issue: MetricIssue): MetricReading.Missing = MetricReading.Missing(
        quantity, source, when (issue) {
            MetricIssue.NOT_COLLECTED -> MetricAvailability.LOADING
            MetricIssue.ACCESS_DENIED -> MetricAvailability.RESTRICTED
            MetricIssue.SOURCE_MISSING -> MetricAvailability.UNAVAILABLE
            else -> MetricAvailability.ERROR
        }, issue, time)

    private fun readGlobalCpuUsage(): Pair<MetricReading<Float>, String> {
        val source = MetricSource.PROC_STAT
        val quantity = MetricQuantity.CPU_GLOBAL_USAGE
        val time = cpuSampleTime()
        fun missing(issue: MetricIssue, label: String): Pair<MetricReading<Float>, String> =
            cpuMissing(quantity, source, time, issue) to label
        val line = try {
            File("/proc/stat").bufferedReader().use { it.readLine() }
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (_: SecurityException) {
            prevCpuTicks = null
            return missing(MetricIssue.ACCESS_DENIED, "Acesso restrito a /proc/stat")
        } catch (_: java.io.FileNotFoundException) {
            prevCpuTicks = null
            return missing(MetricIssue.SOURCE_MISSING, "/proc/stat indisponível ou restrito")
        } catch (_: Exception) {
            prevCpuTicks = null
            return missing(MetricIssue.COLLECTION_FAILED, "Falha ao ler /proc/stat")
        }
        val current = line?.let { parseAggregateCpuTicks(it) }
        if (current == null) {
            prevCpuTicks = null
            return missing(MetricIssue.INVALID_VALUE, "Formato inválido de /proc/stat")
        }
        val delta = globalCpuDelta(prevCpuTicks, current)
        prevCpuTicks = current
        return when (delta) {
            is CpuDelta.Available -> MetricReading.Available(quantity, source, delta.percent,
                MetricQuality.DERIVED, time, 10_000L) to "Kernel /proc/stat"
            is CpuDelta.Missing -> when (delta.issue) {
                CpuDeltaIssue.FIRST_SAMPLE, CpuDeltaIssue.NO_ELAPSED_TICKS ->
                    missing(MetricIssue.NOT_COLLECTED, "A aguardar intervalo de /proc/stat")
                else -> missing(MetricIssue.INVALID_VALUE, "Intervalo de /proc/stat inválido; nova referência")
            }
        }
    }

    private fun readLoadAverages(): List<MetricReading<Double>> {
        val time = cpuSampleTime()
        val source = MetricSource.PROC_LOADAVG
        val quantity = MetricQuantity.CPU_LOAD_AVERAGE
        fun missing(issue: MetricIssue): List<MetricReading<Double>> =
            List(3) { cpuMissing(quantity, source, time, issue) }
        val line = try { File("/proc/loadavg").bufferedReader().use { it.readLine() } }
        catch (cancelled: CancellationException) { throw cancelled }
        catch (_: SecurityException) { return missing(MetricIssue.ACCESS_DENIED) }
        catch (_: java.io.FileNotFoundException) { return missing(MetricIssue.SOURCE_MISSING) }
        catch (_: Exception) { return missing(MetricIssue.COLLECTION_FAILED) }
        val load = line?.let { parseCpuLoadAverages(it) } ?: return missing(MetricIssue.INVALID_VALUE)
        return listOf(load.oneMinute, load.fiveMinutes, load.fifteenMinutes).map {
            MetricReading.Available(quantity, source, it, MetricQuality.MEASURED, time, 10_000L)
        }
    }

    private fun readOwnCpuUsage(processors: Int): Pair<MetricReading<Float>, Long?> {
        val time = cpuSampleTime()
        val nowWall = time.elapsedRealtimeMs
        val nowCpu = Process.getElapsedCpuTime()
        val percent = processCapacityPercent(prevWallMs, nowWall, prevProcessCpuMs, nowCpu,
            prevProcessCount, processors)
        val window = if (percent != null) nowWall - prevWallMs else null
        prevWallMs = nowWall
        prevProcessCpuMs = nowCpu
        prevProcessCount = processors
        return (if (percent == null)
            cpuMissing(MetricQuantity.CPU_PROCESS_USAGE, MetricSource.PROCESS_CPU_CLOCK, time, MetricIssue.NOT_COLLECTED)
        else MetricReading.Available(MetricQuantity.CPU_PROCESS_USAGE, MetricSource.PROCESS_CPU_CLOCK,
            percent, MetricQuality.DERIVED, time, 10_000L)) to window
    }

    private fun collectStorageSnapshot(
        includeSecondaryVolumes: Boolean,
        nowMs: Long,
        forceRefresh: Boolean
    ): StorageSnapshot {
        val ttl = if (includeSecondaryVolumes) STORAGE_ACTIVE_TTL_MS else STORAGE_BACKGROUND_TTL_MS
        val dataDir = Environment.getDataDirectory()
        val primaryKey = filesystemKey(dataDir.path)
        val primaryIdentity = MetricInstance.StorageVolume(primaryKey ?: "internal-data")
        val reused = lastPrimaryStorage?.takeIf { it.usage.instance == primaryIdentity }
            ?.reusableAt(nowMs, ttl, forceRefresh)
        var missing: MetricReading.Missing? = null
        val primary = reused ?: run {
            // Invalidate the old sample before attempting a refresh; failure cannot revive it.
            lastPrimaryStorage = null
            val sampledAt = MetricSampleTime(SystemClock.elapsedRealtime(), System.currentTimeMillis())
            var issue = MetricIssue.INVALID_VALUE
            val raw = try {
                val stat = StatFs(dataDir.path)
                filesystemCapacity(stat.totalBytes, stat.freeBytes, stat.availableBytes)
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: SecurityException) {
                issue = MetricIssue.ACCESS_DENIED
                null
            } catch (_: Exception) {
                issue = MetricIssue.COLLECTION_FAILED
                null
            }
            val fresh = StorageCapacitySample.create(
                raw?.totalBytes, raw?.availableToAppBytes, primaryIdentity, sampledAt, ttl, raw?.freeBytes
            )
            if (fresh == null) {
                missing = MetricReading.Missing(
                    quantity = MetricQuantity.STORAGE_USAGE,
                    source = MetricSource.STAT_FS,
                    availability = if (issue == MetricIssue.ACCESS_DENIED) MetricAvailability.RESTRICTED else MetricAvailability.ERROR,
                    issue = issue,
                    attemptedAt = sampledAt,
                    instance = primaryIdentity
                )
            }
            lastPrimaryStorage = fresh
            fresh
        }

        val primaryVolume = primary?.toVolume("Armazenamento Interno (/data)", dataDir.path, true)
            ?.copy(filesystemKey = primaryKey)
        val volumes = mutableListOf<StorageVolumeInfo>()
        primaryVolume?.let { volumes.add(it) }

        // The secondary scan cadence is not reset by a primary sample.
        val lastScan = lastSecondaryStorageAtMs
        val scanCurrent = lastScan != null && nowMs >= lastScan &&
            nowMs - lastScan < STORAGE_ACTIVE_TTL_MS
        if (includeSecondaryVolumes && (forceRefresh || !scanCurrent)) {
            lastSecondaryStorage = emptyList()
            lastSecondaryStorageAtMs = null
            val scanStartedAt = SystemClock.elapsedRealtime()
            val secondary = mutableListOf<StorageVolumeInfo>()
            fun readVolume(name: String, path: String, localKey: String, external: Boolean = false): StorageVolumeInfo? {
                val sampledAt = MetricSampleTime(SystemClock.elapsedRealtime(), System.currentTimeMillis())
                if (external && !externalMounted(path)) return null
                // Suppress an emulated view only when Android confirms the same backing UUID.
                if (external && isEmulatedAliasOfData(path, dataDir)) return null
                val raw = safeStatFs(path) ?: return null
                val key = filesystemKey(path)
                return StorageCapacitySample.create(
                    raw.totalBytes, raw.availableToAppBytes, MetricInstance.StorageVolume(key ?: localKey),
                    sampledAt, STORAGE_ACTIVE_TTL_MS, raw.freeBytes
                )?.toVolume(name, path, false)?.copy(filesystemKey = key, external = external)
            }
            val rootDir = Environment.getRootDirectory()
            fun addDistinct(volume: StorageVolumeInfo) {
                if (volume.filesystemKey == null || (volumes + secondary).none { it.filesystemKey == volume.filesystemKey })
                    secondary.add(volume)
            }
            readVolume("Partição do Sistema (/system)", rootDir.path, "system-root")?.let { addDistinct(it) }
            try {
                val extDirs = appContext.getExternalFilesDirs(null)
                extDirs.forEachIndexed { idx, file ->
                    if (file != null && file.exists()) {
                        val volume = readVolume(
                            if (idx == 0) "Volume Externo Principal" else "Volume Externo #${idx + 1}",
                            file.path, "external-slot-$idx", external = true
                        )
                        volume?.let { addDistinct(it) }
                    }
                }
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
                // Keep only the readings actually obtained during this attempt.
            }
            lastSecondaryStorage = secondary.toList()
            lastSecondaryStorageAtMs = scanStartedAt
            val publishedAt = SystemClock.elapsedRealtime()
            volumes.addAll(secondary.filter { it.usageReading?.currentValueAt(publishedAt) != null })
        } else if (!forceRefresh && scanCurrent) {
            lastSecondaryStorage = lastSecondaryStorage.filter { volume ->
                reusableFilesystem(volume.external, !volume.external || externalMounted(volume.path),
                    volume.filesystemKey, filesystemKey(volume.path),
                    volume.external && isEmulatedAliasOfData(volume.path, dataDir))
            }
            volumes.addAll(lastSecondaryStorage.mapNotNull { it.reusableStorageVolume(nowMs) })
        }
        // If the collection itself exceeded validity, do not publish an expired primary.
        val publishedAt = SystemClock.elapsedRealtime()
        val usablePrimary = primary?.takeIf { it.usage.currentValueAt(publishedAt) != null }
        val usableVolume = primaryVolume?.takeIf { usablePrimary != null }
        return StorageSnapshot(
            internalTotalBytes = usableVolume?.totalBytes ?: 0L,
            internalUsedBytes = usableVolume?.usedBytes ?: 0L,
            internalAvailableBytes = usableVolume?.availableBytes ?: 0L,
            internalUsedPercent = usableVolume?.usedPercent ?: 0f,
            volumes = volumes.filter {
                (!it.isPrimary || usableVolume != null) && it.usageReading?.currentValueAt(publishedAt) != null
            },
            usageAvailable = usablePrimary != null,
            internalReading = primary?.usage ?: missing,
            internalFreeBytes = usableVolume?.freeBytes,
            internalReservedFreeBytes = usableVolume?.reservedFreeBytes
        )
    }

    private fun safeStatFs(path: String): FilesystemCapacity? {
        return try {
            val stat = StatFs(path)
            filesystemCapacity(stat.totalBytes, stat.freeBytes, stat.availableBytes)
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (_: Exception) {
            null
        }
    }

    // st_dev identifies a filesystem locally, not a physical storage device.
    // Do not infer identity from capacity or sum these logical partitions.
    private fun filesystemKey(path: String): String? = try {
        "fs-${android.system.Os.stat(path).st_dev}"
    } catch (cancelled: CancellationException) { throw cancelled }
      catch (_: Exception) { null }

    private fun isEmulatedAliasOfData(path: String, dataDir: File): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return false
        return try {
            val manager = appContext.getSystemService(Context.STORAGE_SERVICE) as? android.os.storage.StorageManager
                ?: return false
            val file = File(path)
            isVerifiedEmulatedAlias(
                manager.getStorageVolume(file)?.isEmulated == true,
                manager.getUuidForPath(file)?.toString(),
                manager.getUuidForPath(dataDir)?.toString())
        } catch (cancelled: CancellationException) { throw cancelled }
          catch (_: Exception) { false }
    }

    private fun externalMounted(path: String): Boolean = try {
        Environment.getExternalStorageState(File(path)) in
            setOf(Environment.MEDIA_MOUNTED, Environment.MEDIA_MOUNTED_READ_ONLY)
    } catch (cancelled: CancellationException) { throw cancelled }
      catch (_: Exception) { false }

    private fun collectBatterySnapshot(): BatterySnapshot {
        val intent = try { appContext.registerReceiver(null, batteryIntentFilter) }
        catch (cancelled: CancellationException) { throw cancelled }
        catch (_: Exception) { null }
        val bm = batteryManager
        fun property(id: Int): Int? = try {
            bm?.getIntProperty(id)?.takeUnless { it == Int.MIN_VALUE }
        } catch (cancelled: CancellationException) { throw cancelled }
          catch (_: Exception) { null }
        fun extra(key: String): Int? = intent?.takeIf { it.hasExtra(key) }
            ?.getIntExtra(key, Int.MIN_VALUE)?.takeUnless { it == Int.MIN_VALUE }

        val level = batteryLevelPercent(extra(BatteryManager.EXTRA_LEVEL), extra(BatteryManager.EXTRA_SCALE))
            ?: property(BatteryManager.BATTERY_PROPERTY_CAPACITY)?.takeIf { it in 0..100 }
        val status = extra(BatteryManager.EXTRA_STATUS)
        val statusLabel = when (status) {
            BatteryManager.BATTERY_STATUS_CHARGING -> "A carregar"
            BatteryManager.BATTERY_STATUS_DISCHARGING -> "Em descarga"
            BatteryManager.BATTERY_STATUS_FULL -> "Carga completa"
            BatteryManager.BATTERY_STATUS_NOT_CHARGING -> "Não está a carregar"
            BatteryManager.BATTERY_STATUS_UNKNOWN -> "Desconhecido"
            else -> "Não disponível"
        }
        val plugged = extra(BatteryManager.EXTRA_PLUGGED)
        val pluggedTypes = listOf(BatteryManager.BATTERY_PLUGGED_AC to "Adaptador AC",
            BatteryManager.BATTERY_PLUGGED_USB to "Porta USB",
            BatteryManager.BATTERY_PLUGGED_WIRELESS to "Carregamento Sem Fios",
            BatteryManager.BATTERY_PLUGGED_DOCK to "Base / Dock")
        val mask = pluggedTypes.fold(0) { acc, (flag, _) -> acc or flag }
        val source = when {
            plugged == null || plugged < 0 -> "Não disponível"
            plugged == 0 -> "Sem alimentação externa"
            (plugged and mask.inv()) != 0 -> "Fonte externa não identificada"
            else -> pluggedTypes.filter { (flag, _) -> (plugged and flag) != 0 }.joinToString(" + ") { it.second }
        }
        val temp = batteryBroadcastCelsius(extra(BatteryManager.EXTRA_TEMPERATURE))
            ?.takeIf { it > -50.0 && it < 200.0 }?.toFloat()
        val health = extra(BatteryManager.EXTRA_HEALTH)
        val healthLabel = when (health) {
            BatteryManager.BATTERY_HEALTH_GOOD -> "Boa"
            BatteryManager.BATTERY_HEALTH_OVERHEAT -> "Sobreaquecimento"
            BatteryManager.BATTERY_HEALTH_DEAD -> "Falha: bateria reportada como morta"
            BatteryManager.BATTERY_HEALTH_OVER_VOLTAGE -> "Sobretensão"
            BatteryManager.BATTERY_HEALTH_COLD -> "Fria"
            BatteryManager.BATTERY_HEALTH_UNSPECIFIED_FAILURE -> "Falha não especificada"
            BatteryManager.BATTERY_HEALTH_UNKNOWN -> "Desconhecida"
            else -> "Não disponível"
        }
        return BatterySnapshot(
            levelPercent = level,
            isCharging = status == BatteryManager.BATTERY_STATUS_CHARGING,
            statusLabel = statusLabel,
            chargeSource = source,
            temperatureCelsius = temp,
            voltageMv = batteryVoltageMillivolts(extra(BatteryManager.EXTRA_VOLTAGE)),
            healthLabel = healthLabel,
            technology = intent?.getStringExtra(BatteryManager.EXTRA_TECHNOLOGY)?.takeIf { it.isNotBlank() },
            currentNowUa = batteryCurrentMicroamps(property(BatteryManager.BATTERY_PROPERTY_CURRENT_NOW)),
            statusCode = status, healthCode = health, pluggedCode = plugged
        )
    }

    private fun collectThermalSnapshot(
        batteryTemp: Float?,
        scanAllZones: Boolean,
        nowMs: Long,
        forceRefresh: Boolean
    ): ThermalSnapshot {
        val rediscover = !thermalZoneProbeDone || (scanAllZones &&
            !cacheIsCurrent(lastThermalProbeAtMs, nowMs, 60_000L, false))
        if (rediscover) {
            val discovered = mutableListOf<Pair<String, File>>()
            try {
                val thermalDir = File("/sys/class/thermal")
                if (thermalDir.exists() && thermalDir.isDirectory && thermalDir.canRead()) {
                    thermalDir.listFiles { f -> f.name.startsWith("thermal_zone") }
                        ?.filter { thermalZoneIdentity(it.name) != null }
                        ?.sortedBy { it.name.removePrefix("thermal_zone").toIntOrNull() ?: Int.MAX_VALUE }
                        ?.take(16)
                        ?.forEach { zoneDir ->
                            val type = File(zoneDir, "type").takeIf { it.canRead() }
                                ?.readText()?.trim().orEmpty().ifBlank { zoneDir.name }
                            val tempFile = File(zoneDir, "temp")
                            if (tempFile.canRead()) {
                                discovered.add(type to tempFile)
                            }
                        }
                }
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
            }
            cachedThermalZoneEntries = discovered
            cachedPrimaryThermalZoneFile = null
            cachedPrimaryThermalZoneType = null
            lastThermalZones = emptyList()
            lastFullThermalScanAtMs = null
            lastThermalProbeAtMs = nowMs
            discovered.firstOrNull { (type, _) ->
                val lower = type.lowercase(Locale.ROOT)
                lower.contains("cpu") || lower.contains("soc") || lower.contains("tsens") || lower.contains("ap")
            }?.let { (type, tempFile) ->
                cachedPrimaryThermalZoneFile = tempFile
                cachedPrimaryThermalZoneType = type
            }
            thermalZoneProbeDone = true
        }

        val shouldReadAllZones = scanAllZones &&
            !cacheIsCurrent(lastFullThermalScanAtMs, nowMs, THERMAL_FULL_SCAN_TTL_MS, forceRefresh)

        fun readZone(type: String, tempFile: File): TimedThermalZone? {
            val rawTemp = readLongFromFile(tempFile.absolutePath) ?: return null
            // Linux thermal-zone temp is millidegrees Celsius; use the source contract.
            val celsius = thermalSysfsCelsius(rawTemp)?.takeIf { it in -30.0..130.0 }?.toFloat() ?: return null
            val id = thermalZoneIdentity(tempFile.parentFile?.name.orEmpty()) ?: return null
            return TimedThermalZone(tempFile.absolutePath,
                ThermalZoneReading(type = type, temperatureCelsius = celsius, id = id), SystemClock.elapsedRealtime())
        }

        if (shouldReadAllZones) {
            // A failed fresh scan cannot revive values from the previous scan.
            lastThermalZones = emptyList()
            lastThermalZones = cachedThermalZoneEntries.orEmpty().mapNotNull { (type, tempFile) ->
                readZone(type, tempFile)
            }
            lastFullThermalScanAtMs = nowMs
        } else if (!scanAllZones) {
            if (forceRefresh) lastThermalZones = emptyList()
            cachedPrimaryThermalZoneFile?.let { tempFile ->
                val reading = readZone(cachedPrimaryThermalZoneType ?: "cpu", tempFile)
                lastThermalZones = replaceThermalZone(lastThermalZones, tempFile.absolutePath, reading)
            }
        }

        val pm = powerManager
        val statusCode = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q && pm != null) {
            try { pm.currentThermalStatus }
            catch (cancelled: CancellationException) { throw cancelled }
            catch (_: Exception) { null }
        } else null
        val thermalStatusLabel = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q && pm != null) {
            when (statusCode) {
                PowerManager.THERMAL_STATUS_NONE -> "Normal"
                PowerManager.THERMAL_STATUS_LIGHT -> "Moderada"
                PowerManager.THERMAL_STATUS_MODERATE -> "Elevada"
                PowerManager.THERMAL_STATUS_SEVERE -> "Severa"
                PowerManager.THERMAL_STATUS_CRITICAL -> "Crítica"
                PowerManager.THERMAL_STATUS_EMERGENCY -> "Emergência"
                PowerManager.THERMAL_STATUS_SHUTDOWN -> "Corte Térmico"
                else -> "Não disponível"
            }
        } else {
            "API < 29 (Não disponível)"
        }

        val headroomAttempted = shouldReadAllZones && Build.VERSION.SDK_INT >= Build.VERSION_CODES.R && pm != null &&
            !cacheIsCurrent(lastThermalHeadroomAttemptAtMs, nowMs, 10_000L, false)
        lastThermalHeadroom = headroomBeforeRefresh(lastThermalHeadroom, forceRefresh, headroomAttempted)
        if (headroomAttempted && pm != null && Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            lastThermalHeadroomAttemptAtMs = SystemClock.elapsedRealtime()
            try {
                validThermalHeadroom(pm.getThermalHeadroom(0))?.let { h ->
                    lastThermalHeadroom = TimedHeadroom(h, SystemClock.elapsedRealtime())
                }
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
                // No previous headroom is revived after an attempted refresh.
            }
        }

        val publishedAt = SystemClock.elapsedRealtime()
        lastThermalZones = validThermalZones(lastThermalZones, publishedAt, THERMAL_FULL_SCAN_TTL_MS)
        val resolvedZones = lastThermalZones.map { it.value }
        val headroom = lastThermalHeadroom?.takeIf {
            cacheIsCurrent(it.sampledAtMs, publishedAt, THERMAL_FULL_SCAN_TTL_MS, false)
        }?.value
        val primaryCpuOrSocTemp = lastThermalZones.firstOrNull {
            it.key == cachedPrimaryThermalZoneFile?.absolutePath
        }?.value ?: resolvedZones.firstOrNull {
            val t = it.type.lowercase(Locale.ROOT)
            t.contains("cpu") || t.contains("soc") || t.contains("tsens") || t.contains("ap")
        } ?: resolvedZones.firstOrNull()

        val deviceTemp = primaryCpuOrSocTemp?.temperatureCelsius ?: batteryTemp
        val tempSource = when {
            primaryCpuOrSocTemp != null -> "Sensor ${primaryCpuOrSocTemp.type}"
            batteryTemp != null -> "Sensor da Bateria (sensor CPU indisponível)"
            else -> "Não disponível"
        }

        val snapshot = ThermalSnapshot(
            deviceTempCelsius = deviceTemp,
            tempSource = tempSource,
            thermalStatusLabel = thermalStatusLabel,
            thermalHeadroom = headroom,
            zones = resolvedZones,
            statusCode = statusCode
        )
        return snapshot
    }

    private fun getOrBuildSystemInfo(nowMs: Long = SystemClock.elapsedRealtime()): AndroidSystemInfo {
        val cached = cachedStaticSystemInfo
        if (cached != null) {
            return cached.copy(uptimeMillis = nowMs)
        }

        val securityPatch = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            Build.VERSION.SECURITY_PATCH.takeIf { it.isNotBlank() }
        } else null

        val socMan = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            Build.SOC_MANUFACTURER.takeIf { it.isNotBlank() && it != Build.UNKNOWN }
        } else null

        val socModel = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            Build.SOC_MODEL.takeIf { it.isNotBlank() && it != Build.UNKNOWN }
        } else null

        val osKernel = System.getProperty("os.version").orEmpty()
        val procVersion = try {
            val file = File("/proc/version")
            if (file.canRead()) file.readText().trim().takeIf { it.isNotBlank() } else null
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (_: Exception) {
            null
        }

        val built = AndroidSystemInfo(
            androidVersion = Build.VERSION.RELEASE ?: "Desconhecida",
            apiLevel = Build.VERSION.SDK_INT,
            securityPatch = securityPatch,
            manufacturer = Build.MANUFACTURER.replaceFirstChar { it.titlecase(Locale.ROOT) },
            brand = Build.BRAND.replaceFirstChar { it.titlecase(Locale.ROOT) },
            model = Build.MODEL,
            device = Build.DEVICE,
            board = Build.BOARD,
            hardware = Build.HARDWARE,
            product = Build.PRODUCT,
            bootloader = Build.BOOTLOADER,
            fingerprint = Build.FINGERPRINT,
            socManufacturer = socMan,
            socModel = socModel,
            kernelVersion = osKernel.ifBlank { procVersion?.substringBefore(" (") ?: "Não disponível" },
            kernelFullString = procVersion,
            osArch = System.getProperty("os.arch") ?: Build.SUPPORTED_ABIS.firstOrNull().orEmpty(),
            uptimeMillis = SystemClock.elapsedRealtime(),
            javaVmVersion = System.getProperty("java.vm.version") ?: "ART"
        )
        cachedStaticSystemInfo = built
        return built
    }

    suspend fun runFullDiagnostics(state: SystemOverviewState): DiagnosticReport = withContext(Dispatchers.IO) {
        val state = state.currentAt(SystemClock.elapsedRealtime())
        val checks = mutableListOf<DiagnosticCheckItem>()

        val ramStatus = when {
            state.ram.lowMemory -> DiagnosticStatus.CRITICAL
            !state.ram.usageAvailable -> DiagnosticStatus.UNAVAILABLE
            state.ram.usagePercent >= 90f -> DiagnosticStatus.CRITICAL
            state.ram.usagePercent >= 78f -> DiagnosticStatus.WARNING
            else -> DiagnosticStatus.PASS
        }
        checks.add(
            DiagnosticCheckItem(
                id = "ram_check",
                category = "Memória RAM",
                title = "Disponibilidade e Pressão de Memória",
                detail = when (ramStatus) {
                    DiagnosticStatus.UNAVAILABLE -> "Leitura da memória indisponível."
                    DiagnosticStatus.CRITICAL -> "Pressão ou utilização elevada de memória."
                    DiagnosticStatus.WARNING -> "Utilização de memória acima do limiar de aviso."
                    DiagnosticStatus.PASS -> "Utilização abaixo do limiar de aviso."
                },
                measuredValue = if (!state.ram.usageAvailable) "Não disponível"
                    else "${state.ram.usagePercent.roundToInt()}% utilizada",
                status = ramStatus
            )
        )

        val is64Bit = state.cpu.supportedAbis.any { it.contains("64") }
        val cpuStatus = when {
            state.cpu.usagePercent == null || state.cpu.usageSourceLabel != "Kernel /proc/stat" -> DiagnosticStatus.UNAVAILABLE
            state.cpu.usagePercent >= 90f -> DiagnosticStatus.WARNING
            else -> DiagnosticStatus.PASS
        }
        checks.add(
            DiagnosticCheckItem(
                id = "cpu_check",
                category = "Processador",
                title = "Arquitetura e Carga de Processamento",
                detail = "${state.cpu.coreCount} processadores disponíveis ao app • ABI ${if (is64Bit) "64-bit" else "32-bit"} • Fonte global: ${state.cpu.usageSourceLabel}",
                measuredValue = if (cpuStatus == DiagnosticStatus.UNAVAILABLE) "Não disponível"
                    else state.cpu.usagePercent?.let { "${it.roundToInt()}%" } ?: "Não disponível",
                status = cpuStatus
            )
        )

        val storageStatus = when {
            !state.storage.usageAvailable -> DiagnosticStatus.UNAVAILABLE
            state.storage.internalUsedPercent >= 94f -> DiagnosticStatus.CRITICAL
            state.storage.internalUsedPercent >= 84f -> DiagnosticStatus.WARNING
            else -> DiagnosticStatus.PASS
        }
        checks.add(
            DiagnosticCheckItem(
                id = "storage_check",
                category = "Armazenamento",
                title = "Capacidade de Armazenamento Interno",
                detail = when (storageStatus) {
                    DiagnosticStatus.UNAVAILABLE -> "Leitura do armazenamento indisponível."
                    DiagnosticStatus.PASS -> "Utilização abaixo do limiar de aviso."
                    else -> "Recomenda-se libertar espaço de armazenamento."
                },
                measuredValue = if (storageStatus == DiagnosticStatus.UNAVAILABLE) "Não disponível"
                    else "${state.storage.internalUsedPercent.roundToInt()}% ocupado",
                status = storageStatus
            )
        )

        val battTemp = state.battery.temperatureCelsius
        val battStatus = batteryAssessment(state.battery)
        checks.add(
            DiagnosticCheckItem(
                id = "battery_check",
                category = "Bateria",
                title = "Saúde Eléctrica e Térmica",
                detail = "Estado: ${state.battery.statusLabel} • Saúde: ${state.battery.healthLabel}",
                measuredValue = buildString {
                    append(state.battery.levelPercent?.let { "$it%" } ?: "N/D")
                    battTemp?.let { append(" • ${String.format(Locale.US, "%.1f", it)} °C") }
                },
                status = battStatus
            )
        )

        val devTemp = state.thermal.deviceTempCelsius
        val thermalStatus = systemThermalAssessment(state.thermal)
        checks.add(
            DiagnosticCheckItem(
                id = "thermal_check",
                category = "Térmica",
                title = "Controlo Térmico do Sistema",
                detail = "Estado PowerManager: ${state.thermal.thermalStatusLabel} (${state.thermal.tempSource})",
                measuredValue = devTemp?.let { "${String.format(Locale.US, "%.1f", it)} °C" } ?: "Não disponível",
                status = thermalStatus
            )
        )

        val apiOk = state.systemInfo.apiLevel >= 26
        checks.add(
            DiagnosticCheckItem(
                id = "security_check",
                category = "Sistema",
                title = "Plataforma Android & Kernel",
                detail = "Android ${state.systemInfo.androidVersion} (API ${state.systemInfo.apiLevel}) • Kernel ${state.systemInfo.kernelVersion} • Verificação apenas de versão; não é uma atestação de segurança.",
                measuredValue = state.systemInfo.securityPatch ?: "Patch N/D",
                status = if (state.systemInfo.apiLevel <= 0) DiagnosticStatus.UNAVAILABLE
                    else if (apiOk) DiagnosticStatus.PASS else DiagnosticStatus.WARNING
            )
        )

        checks.add(
            DiagnosticCheckItem(
                id = "gpu_check",
                category = "Gráficos",
                title = "Identificação do renderizador EGL",
                detail = state.cpu.gpu.renderer?.let { "$it • Identificação de contexto não comprova aceleração física." }
                    ?: "Informações EGL indisponíveis neste dispositivo.",
                measuredValue = if (state.cpu.gpu.available) state.cpu.gpu.rendererEvidenceLabel else "Não disponível",
                status = if (state.cpu.gpu.available) DiagnosticStatus.PASS else DiagnosticStatus.UNAVAILABLE
            )
        )

        val scorable = checks.filter { it.status != DiagnosticStatus.UNAVAILABLE }
        val score = if (scorable.isEmpty()) 0 else {
            val points = scorable.sumOf {
                when (it.status) {
                    DiagnosticStatus.PASS -> 100L
                    DiagnosticStatus.WARNING -> 65L
                    DiagnosticStatus.CRITICAL -> 25L
                    DiagnosticStatus.UNAVAILABLE -> 0L
                }
            }
            (points.toFloat() / scorable.size).roundToInt().coerceIn(0, 100)
        }

        DiagnosticReport(
            timestampMillis = System.currentTimeMillis(),
            checks = checks,
            healthScorePercent = score
        )
    }

    suspend fun runFullBenchmark(): BenchmarkResult = withContext(Dispatchers.Default) {
        val cores = Runtime.getRuntime().availableProcessors().coerceIn(1, 16)
        val cpuStartNs = System.nanoTime()
        val opsPerThread = 25_000
        coroutineScope {
            (0 until cores).map { workerIdx ->
                async {
                    val md = MessageDigest.getInstance("SHA-256")
                    var input = "KERNEL_X_$workerIdx".toByteArray()
                    var primesFound = 0
                    for (i in 0 until opsPerThread) {
                        input = md.digest(input)
                        val candidate = 1000 + (i % 500)
                        if (isPrime(candidate)) primesFound++
                    }
                    primesFound
                }
            }.awaitAll()
        }
        val cpuDurationMs = ((System.nanoTime() - cpuStartNs) / 1_000_000L).coerceAtLeast(1L)
        val totalOps = cores.toLong() * opsPerThread.toLong()
        val cpuOpsPerSec = (totalOps * 1000L) / cpuDurationMs
        val cpuScore = (cpuOpsPerSec / 120L).toInt().coerceIn(100, 25000)

        val memStartNs = System.nanoTime()
        val memBlockBytes = 4 * 1024 * 1024 // 4 MB lightweight buffer to reduce memory spike
        val buffer = ByteArray(memBlockBytes)
        var acc = 0L
        repeat(6) { pass ->
            for (i in buffer.indices step 4) {
                buffer[i] = ((i + pass) and 0xFF).toByte()
                acc += buffer[i]
            }
        }
        val memDurationMs = ((System.nanoTime() - memStartNs) / 1_000_000L).coerceAtLeast(1L)
        val totalMemMb = (6f * memBlockBytes) / (1024f * 1024f)
        val memBandwidth = (totalMemMb / (memDurationMs / 1000f)).coerceAtLeast(1f)

        val (storageMs, writeMbps, readMbps) = withContext(Dispatchers.IO) {
            val testFile = File(context.cacheDir, "kernelx_io_bench.tmp")
            val chunk = ByteArray(256 * 1024) { (it % 251).toByte() }
            val totalBytes = 4 * 1024 * 1024
            val iterations = totalBytes / chunk.size

            val ioStart = System.nanoTime()
            var writeDurationNs = 1L
            var readDurationNs = 1L
            try {
                val wStart = System.nanoTime()
                FileOutputStream(testFile).use { fos ->
                    repeat(iterations) { fos.write(chunk) }
                    fos.fd.sync()
                }
                writeDurationNs = (System.nanoTime() - wStart).coerceAtLeast(1L)

                val readBuf = ByteArray(chunk.size)
                val rStart = System.nanoTime()
                FileInputStream(testFile).use { fis ->
                    while (fis.read(readBuf) != -1) {
                    }
                }
                readDurationNs = (System.nanoTime() - rStart).coerceAtLeast(1L)
            } finally {
                testFile.delete()
            }
            val totalIoMs = ((System.nanoTime() - ioStart) / 1_000_000L).coerceAtLeast(1L)
            val mb = totalBytes / (1024f * 1024f)
            val wMbps = mb / (writeDurationNs / 1_000_000_000f)
            val rMbps = mb / (readDurationNs / 1_000_000_000f)
            Triple(totalIoMs, wMbps, rMbps)
        }

        val totalScore = (cpuScore + (memBandwidth * 2).toInt() + ((writeMbps + readMbps) * 1.5f).toInt())
            .coerceAtLeast(100)

        BenchmarkResult(
            cpuDurationMs = cpuDurationMs,
            cpuOpsPerSecond = cpuOpsPerSec,
            cpuScore = cpuScore,
            memoryDurationMs = memDurationMs,
            memoryBandwidthMbPerSec = memBandwidth,
            storageDurationMs = storageMs,
            storageWriteMbPerSec = writeMbps,
            storageReadMbPerSec = readMbps,
            totalScore = totalScore,
            executedAtMillis = System.currentTimeMillis()
        )
    }

    fun buildDeviceReport(
        state: SystemOverviewState,
        diagnosticReport: DiagnosticReport?,
        benchmarkResult: BenchmarkResult?
    ): String {
        val dateStr = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
            .format(Date(System.currentTimeMillis()))
        val reportElapsedMs = SystemClock.elapsedRealtime()
        val state = state.currentAt(reportElapsedMs)
        val storageCurrent = reportStorageIsCurrent(state.storage.usageAvailable, state.storage.internalReading, reportElapsedMs)
        return buildString {
            appendLine("=== CL-Cleaner — RELATÓRIO DE ENGENHARIA DO SISTEMA ===")
            appendLine("Gerado em: $dateStr")
            appendLine("Última atualização do painel: ${if (state.lastUpdatedMillis > 0L) SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z", Locale.US).format(Date(state.lastUpdatedMillis)) else "Não disponível"}")
            appendLine("As informações podem ter instantes e prazos de validade diferentes.")
            appendLine("Estado Geral: ${state.overallStatus.label}")
            appendLine("Resumo: ${state.overallSummary}")
            state.collectionIssues.forEach { (subsystem, issue) ->
                appendLine("Coleta ${subsystem.name}: ${issue.name}")
            }
            appendLine()
            appendLine("[SISTEMA ANDROID]")
            appendLine("Dispositivo: ${state.systemInfo.manufacturer} ${state.systemInfo.model} (${state.systemInfo.device})")
            appendLine("Android: ${state.systemInfo.androidVersion} (API ${state.systemInfo.apiLevel})")
            appendLine("Kernel Linux: ${state.systemInfo.kernelVersion}")
            appendLine("Arquitetura: ${state.systemInfo.osArch}")
            appendLine("Uptime: ${if (state.systemInfo.apiLevel > 0) formatUptime(state.systemInfo.uptimeMillis) else "Não disponível"}")
            appendLine()
            appendLine("[MEMÓRIA RAM]")
            appendLine("Total: ${if (state.ram.usageAvailable) formatBytes(state.ram.totalBytes) else "Não disponível"}")
            appendLine("Escopo RAM: capacidade visível ao Android, não capacidade física comercial; fonte: ${state.ram.usageSource?.name ?: "Não disponível"}")
            appendLine("Utilizada: ${if (state.ram.usageAvailable) "${formatBytes(state.ram.usedBytes)} (${state.ram.usagePercent.roundToInt()}%)" else "Não disponível"}")
            appendLine("Disponível: ${if (state.ram.usageAvailable) formatBytes(state.ram.availableBytes) else "Não disponível"}")
            appendLine()
            appendLine("[PROCESSADOR & GPU]")
            appendLine("Modelo: ${state.cpu.modelName}")
            appendLine("Processadores disponíveis ao app: ${state.cpu.coreCount}")
            appendLine("Topologia: ${state.cpu.topologySourceLabel}; IDs: ${state.cpu.cores.joinToString(", ") { it.coreIndex.toString() }.ifBlank { "Não disponível" }}")
            appendLine("Utilização: ${state.cpu.usagePercent?.let { "${it.roundToInt()}% (${state.cpu.usageSourceLabel})" } ?: "Não disponível"}")
            fun loadLabel(reading: MetricReading<Double>?): String =
                (reading as? MetricReading.Available<Double>)?.value?.let { String.format(Locale.US, "%.2f", it) }
                    ?: "Não disponível"
            appendLine("Carga média (/proc/loadavg), não percentagem: 1 min ${loadLabel(state.cpu.loadAverageOne)}; 5 min ${loadLabel(state.cpu.loadAverageFive)}; 15 min ${loadLabel(state.cpu.loadAverageFifteen)}")
            val own = (state.cpu.processUsageReading as? MetricReading.Available<Float>)?.value
            appendLine("CPU do próprio processo: ${own?.let { String.format(Locale.US, "%.1f%%", it) } ?: "Não disponível"}")
            if (own != null) appendLine("Janela: ${state.cpu.processWindowMs} ms; denominador: ${state.cpu.processProcessorCount} processadores disponíveis ao app")
            appendLine("GPU: ${state.cpu.gpu.renderer ?: "Não disponível"}")
            appendLine("Evidência EGL: ${state.cpu.gpu.rendererEvidenceLabel}; não comprova aceleração física")
            appendLine()
            appendLine("[ARMAZENAMENTO INTERNO]")
            appendLine("Capacidade: ${if (storageCurrent) formatBytes(state.storage.internalTotalBytes) else "Não disponível ou desatualizado"}")
            appendLine("Utilizado: ${if (storageCurrent) "${formatBytes(state.storage.internalUsedBytes)} (${state.storage.internalUsedPercent.roundToInt()}%)" else "Não disponível ou desatualizado"}")
            appendLine("Disponível: ${if (storageCurrent) formatBytes(state.storage.internalAvailableBytes) else "Não disponível ou desatualizado"}")
            appendLine("Escopo: partição /data; disponível ao app não é todo o espaço livre.")
            appendLine("Livre no filesystem: ${state.storage.internalFreeBytes?.takeIf { storageCurrent }?.let { formatBytes(it) } ?: "Não disponível"}")
            appendLine("Livre reservado: ${state.storage.internalReservedFreeBytes?.takeIf { storageCurrent }?.let { formatBytes(it) } ?: "Não disponível"}")
            (state.storage.internalReading as? MetricReading.Available<*>)?.let { reading ->
                val date = SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z", Locale.US).format(Date(reading.sampledAt.wallTimeMs))
                val status = when (reading.freshnessAt(reportElapsedMs)) {
                    com.example.data.model.MetricFreshness.FRESH -> if (storageCurrent) "nova" else "indisponível"
                    com.example.data.model.MetricFreshness.CACHED -> if (storageCurrent) "cache" else "indisponível"
                    com.example.data.model.MetricFreshness.STALE -> "expirada"
                    com.example.data.model.MetricFreshness.UNKNOWN -> "idade desconhecida"
                }
                appendLine("Amostra de armazenamento: $date ($status)")
            }
            appendLine()
            appendLine("[BATERIA & TÉRMICA]")
            appendLine("Nível: ${state.battery.levelPercent?.let { "$it%" } ?: "Não disponível"} (${state.battery.statusLabel})")
            appendLine("Temperatura Bateria: ${state.battery.temperatureCelsius?.let { String.format(Locale.US, "%.1f °C", it) } ?: "Não disponível"}")
            appendLine("Tensão: ${state.battery.voltageMv?.let { "$it mV" } ?: "Não disponível"}")
            appendLine("Saúde: ${state.battery.healthLabel} (estado informado pelo Android; não é desgaste)")
            appendLine("Corrente instantânea: ${state.battery.currentNowUa?.let { "$it µA" } ?: "Não disponível"}")
            appendLine("Estado térmico oficial: ${state.thermal.thermalStatusLabel}")
            appendLine("Temperatura Dispositivo: ${state.thermal.deviceTempCelsius?.let { String.format(Locale.US, "%.1f °C (%s)", it, state.thermal.tempSource) } ?: "Não disponível"}")
            if (diagnosticReport != null) {
                appendLine()
                appendLine("[DIAGNÓSTICO GERAL — SCORE ${diagnosticReport.healthScorePercent}/100]")
                appendLine("Diagnóstico executado em: ${formatExecutionTime(diagnosticReport.timestampMillis)}")
                appendLine("Resultado da última execução; não é uma avaliação em tempo real.")
                diagnosticReport.checks.forEach {
                    appendLine("- [${it.status.name}] ${it.title}: ${it.measuredValue} (${it.detail})")
                }
            }
            if (benchmarkResult != null) {
                appendLine()
                appendLine("[BENCHMARK DE DESEMPENHO]")
                appendLine("Benchmark executado em: ${formatExecutionTime(benchmarkResult.executedAtMillis)}")
                appendLine("Resultado da última execução; não é uma leitura em tempo real.")
                appendLine("Score Total: ${benchmarkResult.totalScore} pts")
                appendLine("CPU: ${benchmarkResult.cpuScore} pts (${benchmarkResult.cpuDurationMs} ms, ${benchmarkResult.cpuOpsPerSecond} ops/s)")
                appendLine("Memória: ${String.format(Locale.US, "%.1f", benchmarkResult.memoryBandwidthMbPerSec)} MB/s")
                appendLine("Armazenamento Write/Read: ${String.format(Locale.US, "%.1f / %.1f", benchmarkResult.storageWriteMbPerSec, benchmarkResult.storageReadMbPerSec)} MB/s")
            }
            appendLine("===================================================")
            appendLine(appContext.getString(R.string.project_credit))
        }
    }

    private fun formatExecutionTime(timeMillis: Long): String =
        if (timeMillis > 0L) SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z", Locale.US).format(Date(timeMillis))
        else "Não disponível"

    private fun isPrime(n: Int): Boolean {
        if (n < 2) return false
        var d = 2
        while (d * d <= n) {
            if (n % d == 0) return false
            d++
        }
        return true
    }

    private fun readLongFromFile(path: String): Long? {
        return try {
            val file = File(path)
            if (!file.canRead()) null
            else file.readText().trim().toLongOrNull()
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (_: Exception) {
            null
        }
    }

    private fun mapImportance(importance: Int): String {
        return when (importance) {
            ActivityManager.RunningAppProcessInfo.IMPORTANCE_FOREGROUND -> "Primeiro plano"
            ActivityManager.RunningAppProcessInfo.IMPORTANCE_FOREGROUND_SERVICE -> "Serviço ativo"
            ActivityManager.RunningAppProcessInfo.IMPORTANCE_VISIBLE -> "Visível"
            ActivityManager.RunningAppProcessInfo.IMPORTANCE_SERVICE -> "Serviço"
            ActivityManager.RunningAppProcessInfo.IMPORTANCE_CACHED -> "Em cache"
            else -> "Segundo plano"
        }
    }

    companion object {
        private const val MAX_HISTORY = 24
        private const val STORAGE_ACTIVE_TTL_MS = 4_000L
        private const val STORAGE_BACKGROUND_TTL_MS = 10_000L
        private val WHITESPACE_REGEX = Regex("\\s+")

        fun formatBytes(bytes: Long): String {
            if (bytes <= 0L) return "0 B"
            val kb = 1024.0
            val mb = kb * 1024.0
            val gb = mb * 1024.0
            return when {
                bytes >= gb -> String.format(Locale.US, "%.2f GiB", bytes / gb)
                bytes >= mb -> String.format(Locale.US, "%.1f MiB", bytes / mb)
                bytes >= kb -> String.format(Locale.US, "%.0f KiB", bytes / kb)
                else -> "$bytes B"
            }
        }

        fun formatUptime(uptimeMs: Long): String {
            val totalSeconds = (uptimeMs / 1000L).coerceAtLeast(0L)
            val days = totalSeconds / 86400
            val hours = (totalSeconds % 86400) / 3600
            val minutes = (totalSeconds % 3600) / 60
            val seconds = totalSeconds % 60
            return if (days > 0) {
                String.format(Locale.US, "%dd %02dh %02dm %02ds", days, hours, minutes, seconds)
            } else {
                String.format(Locale.US, "%02dh %02dm %02ds", hours, minutes, seconds)
            }
        }
    }
}
