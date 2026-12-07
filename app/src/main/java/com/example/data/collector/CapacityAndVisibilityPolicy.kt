package com.example.data.collector

/** Capacity describes the memory visible to the OS, not advertised physical RAM. */
internal data class OsMemoryCapacity(val totalBytes: Long, val availableBytes: Long) {
    val usedBytes: Long get() = totalBytes - availableBytes
}
internal fun osMemoryCapacity(total: Long?, available: Long?): OsMemoryCapacity? {
    if (total == null || available == null || total <= 0L || available !in 0L..total) return null
    return OsMemoryCapacity(total, available)
}

/** On API 29+ other UIDs are not measurable with ActivityManager.getProcessMemoryInfo.
 * Even on earlier versions a zero for an unverified process is ambiguous.
 */
internal fun visibleProcessPssKb(apiLevel: Int, callerUid: Int, processUid: Int?,
                                rawPssKb: Int?, accessVerified: Boolean): Int? {
    if (apiLevel < 24 || callerUid < 0 || processUid == null || processUid < 0 || !accessVerified) return null
    if (apiLevel >= 29 && processUid != callerUid) return null
    return rawPssKb?.takeIf { it >= 0 }
}

internal data class FilesystemCapacity(val totalBytes: Long, val freeBytes: Long, val availableToAppBytes: Long) {
    val usedBytes: Long get() = totalBytes - freeBytes
    val reservedFreeBytes: Long get() = freeBytes - availableToAppBytes
}
internal fun filesystemCapacity(total: Long?, free: Long?, availableToApp: Long?): FilesystemCapacity? {
    if (total == null || free == null || availableToApp == null ||
        total <= 0L || free !in 0L..total || availableToApp !in 0L..free) return null
    return FilesystemCapacity(total, free, availableToApp)
}

/** Only an adapter-verified identity may deduplicate aliases. Equal capacity is not identity.
 * Keep unknown volumes separately labelled; do not sum them as physical capacity.
 */
internal data class FilesystemCandidate(val localKey: String, val verifiedFilesystemKey: String?,
                                        val capacity: FilesystemCapacity)
internal fun distinctFilesystems(candidates: List<FilesystemCandidate>): List<FilesystemCandidate> {
    val seen = mutableSetOf<String>()
    return candidates.filter { candidate ->
        val key = candidate.verifiedFilesystemKey?.takeIf { it.isNotBlank() }
        key == null || seen.add(key)
    }
}

internal enum class RendererEvidence { UNAVAILABLE, SOFTWARE_INDICATED, REPORTED_RENDERER }
internal fun rendererEvidence(renderer: String?, contextCurrent: Boolean): RendererEvidence {
    if (!contextCurrent || renderer.isNullOrBlank()) return RendererEvidence.UNAVAILABLE
    val name = renderer.lowercase(java.util.Locale.ROOT)
    return if (listOf("swiftshader", "llvmpipe", "softpipe", "software rasterizer").any { it in name })
        RendererEvidence.SOFTWARE_INDICATED else RendererEvidence.REPORTED_RENDERER
}

// Unknown identity cannot prove that an emulated path aliases /data.
internal fun isVerifiedEmulatedAlias(emulated: Boolean, backingUuid: String?, dataUuid: String?): Boolean =
    emulated && !backingUuid.isNullOrBlank() && backingUuid == dataUuid

internal fun reusableFilesystem(external: Boolean, mounted: Boolean,
                                previousKey: String?, currentKey: String?, aliasOfData: Boolean): Boolean =
    (!external || (mounted && !aliasOfData)) &&
        (previousKey == null || previousKey == currentKey)
