package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Android
import androidx.compose.material.icons.rounded.BatteryChargingFull
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.DeveloperBoard
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.SdStorage
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.PermanentDrawerSheet
import androidx.compose.material3.PermanentNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.BuildConfig
import com.example.data.model.TelemetryScope
import com.example.ui.components.CleanerLogo
import com.example.ui.components.CleanerFooter
import com.example.ui.screens.AndroidSystemScreen
import com.example.ui.screens.BatteryScreen
import com.example.ui.screens.CpuScreen
import com.example.ui.screens.CreatorDashboardScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.DiagnosticsScreen
import com.example.ui.screens.RamScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.StorageScreen
import com.example.ui.theme.LocalKernelXColors
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.collect
import java.text.DateFormat
import java.util.Date
import java.util.Locale

enum class KernelDestination(
    val route: String,
    val title: String,
    val shortLabel: String,
    val icon: ImageVector,
    val telemetryScope: TelemetryScope,
    val showInBottomBar: Boolean = false
) {
    OVERVIEW(
        route = "overview",
        title = "Visão Geral",
        shortLabel = "Visão Geral",
        icon = Icons.Rounded.Dashboard,
        telemetryScope = TelemetryScope.OVERVIEW,
        showInBottomBar = true
    ),
    RAM(
        route = "ram",
        title = "Memória RAM",
        shortLabel = "RAM",
        icon = Icons.Rounded.Memory,
        telemetryScope = TelemetryScope.RAM,
        showInBottomBar = true
    ),
    CPU(
        route = "cpu",
        title = "Processador (CPU)",
        shortLabel = "CPU",
        icon = Icons.Rounded.DeveloperBoard,
        telemetryScope = TelemetryScope.CPU,
        showInBottomBar = true
    ),
    STORAGE(
        route = "storage",
        title = "Armazenamento",
        shortLabel = "Disco",
        icon = Icons.Rounded.SdStorage,
        telemetryScope = TelemetryScope.STORAGE
    ),
    BATTERY(
        route = "battery",
        title = "Bateria",
        shortLabel = "Bateria",
        icon = Icons.Rounded.BatteryChargingFull,
        telemetryScope = TelemetryScope.BATTERY
    ),
    SYSTEM(
        route = "system",
        title = "Sistema Android",
        shortLabel = "Sistema",
        icon = Icons.Rounded.Android,
        telemetryScope = TelemetryScope.STATIC
    ),
    DIAGNOSTICS(
        route = "diagnostics",
        title = "Diagnóstico",
        shortLabel = "Diagnóstico",
        icon = Icons.Rounded.Build,
        telemetryScope = TelemetryScope.DIAGNOSTICS,
        showInBottomBar = true
    ),
    CREATOR(
        route = "creator",
        title = "Creator Dashboard",
        shortLabel = "Criador",
        icon = Icons.Rounded.Person,
        telemetryScope = TelemetryScope.STATIC,
        showInBottomBar = true
    ),
    SETTINGS(
        route = "settings",
        title = "Definições",
        shortLabel = "Definições",
        icon = Icons.Rounded.Settings,
        telemetryScope = TelemetryScope.STATIC
    );

    companion object {
        fun fromRoute(route: String?): KernelDestination {
            return entries.firstOrNull { it.route == route } ?: OVERVIEW
        }
    }
}

private val BottomBarDestinations = KernelDestination.entries.filter { it.showInBottomBar }

@Composable
fun KernelXApp(
    viewModel: KernelXViewModel,
    modifier: Modifier = Modifier
) {
    val isPaused by viewModel.isMonitoringPaused.collectAsStateWithLifecycle()

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: KernelDestination.OVERVIEW.route
    val currentDest = remember(currentRoute) { KernelDestination.fromRoute(currentRoute) }

    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_START -> viewModel.setAppForeground(true)
                Lifecycle.Event.ON_STOP -> viewModel.setAppForeground(false)
                else -> {}
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    LaunchedEffect(currentDest) {
        viewModel.setActiveTelemetryScope(currentDest.telemetryScope)
    }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val showMessage = remember(snackbarHostState, scope) {
        { msg: String ->
            scope.launch {
                snackbarHostState.currentSnackbarData?.dismiss()
                snackbarHostState.showSnackbar(msg)
            }
            Unit
        }
    }

    LaunchedEffect(viewModel, showMessage) {
        viewModel.preferenceMessages.collect { showMessage(it) }
    }

    val navigateTo = remember(navController) {
        { dest: KernelDestination ->
            if (navController.currentDestination?.route != dest.route) {
                navController.navigate(dest.route) {
                    popUpTo(navController.graph.findStartDestination().id) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            }
        }
    }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isExpanded = maxWidth >= 840.dp

        if (isExpanded) {
            PermanentNavigationDrawer(
                drawerContent = {
                    PermanentDrawerSheet(
                        modifier = Modifier.width(280.dp),
                        drawerContainerColor = MaterialTheme.colorScheme.surface
                    ) {
                        KernelDrawerContent(
                            currentDest = currentDest,
                            isPaused = isPaused,
                            onSelect = navigateTo
                        )
                    }
                }
            ) {
                KernelScaffold(
                    currentDest = currentDest,
                    isExpanded = true,
                    isPaused = isPaused,
                    snackbarHostState = snackbarHostState,
                    onOpenDrawer = {},
                    onTogglePause = viewModel::toggleMonitoringPaused,
                    onRefreshNow = viewModel::refreshNow,
                    onNavigateBottom = navigateTo,
                    navController = navController,
                    viewModel = viewModel,
                    onNavigateTo = navigateTo,
                    onShowMessage = showMessage
                )
            }
        } else {
            val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
            BackHandler(enabled = drawerState.isOpen) {
                scope.launch { drawerState.close() }
            }
            ModalNavigationDrawer(
                drawerState = drawerState,
                drawerContent = {
                    ModalDrawerSheet(
                        modifier = Modifier.width(300.dp),
                        drawerContainerColor = MaterialTheme.colorScheme.surface
                    ) {
                        KernelDrawerContent(
                            currentDest = currentDest,
                            isPaused = isPaused,
                            onSelect = { dest ->
                                scope.launch { drawerState.close() }
                                navigateTo(dest)
                            }
                        )
                    }
                }
            ) {
                KernelScaffold(
                    currentDest = currentDest,
                    isExpanded = false,
                    isPaused = isPaused,
                    snackbarHostState = snackbarHostState,
                    onOpenDrawer = { scope.launch { drawerState.open() } },
                    onTogglePause = viewModel::toggleMonitoringPaused,
                    onRefreshNow = viewModel::refreshNow,
                    onNavigateBottom = navigateTo,
                    navController = navController,
                    viewModel = viewModel,
                    onNavigateTo = navigateTo,
                    onShowMessage = showMessage
                )
            }
        }
    }
}

@Composable
private fun KernelDrawerContent(
    currentDest: KernelDestination,
    isPaused: Boolean,
    onSelect: (KernelDestination) -> Unit
) {
    val ext = LocalKernelXColors.current
    Column(
        modifier = Modifier
            .fillMaxHeight()
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 12.dp, vertical = 14.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(ext.cardBackground)
                .border(1.dp, ext.cardBorder, RoundedCornerShape(16.dp))
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CleanerLogo(46.dp, Modifier.testTag("brand_logo_drawer"))
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "CL-Cleaner",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = ext.cyanAccent
                )
                Text(
                    text = "v${BuildConfig.VERSION_NAME}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Box(
                modifier = Modifier
                    .size(9.dp)
                    .clip(CircleShape)
                    .background(if (isPaused) ext.amberAlert else ext.cyberGreen)
            )
        }

        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = "MENU DE NAVEGAÇÃO",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
        )

        KernelDestination.entries.forEach { dest ->
            if (dest == KernelDestination.CREATOR) {
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 8.dp, horizontal = 8.dp),
                    color = ext.cardBorder.copy(alpha = 0.5f)
                )
            }
            val selected = currentDest == dest
            NavigationDrawerItem(
                selected = selected,
                onClick = { onSelect(dest) },
                icon = {
                    Icon(
                        imageVector = dest.icon,
                        contentDescription = dest.title
                    )
                },
                label = {
                    Text(
                        text = dest.title,
                        style = MaterialTheme.typography.labelLarge,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                colors = NavigationDrawerItemDefaults.colors(
                    selectedContainerColor = ext.cyanAccent.copy(alpha = 0.14f),
                    selectedIconColor = ext.cyanAccent,
                    selectedTextColor = ext.cyanAccent,
                    unselectedContainerColor = Color.Transparent,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurface
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .padding(vertical = 2.dp)
                    .testTag("drawer_item_${dest.route}")
            )
        }

        Spacer(modifier = Modifier.weight(1f))
        Spacer(modifier = Modifier.height(16.dp))
        CleanerFooter(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            tag = "drawer_footer"
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun KernelScaffold(
    currentDest: KernelDestination,
    isExpanded: Boolean,
    isPaused: Boolean,
    snackbarHostState: SnackbarHostState,
    onOpenDrawer: () -> Unit,
    onTogglePause: () -> Unit,
    onRefreshNow: () -> Unit,
    onNavigateBottom: (KernelDestination) -> Unit,
    navController: NavHostController,
    viewModel: KernelXViewModel,
    onNavigateTo: (KernelDestination) -> Unit,
    onShowMessage: (String) -> Unit
) {
    val ext = LocalKernelXColors.current
    val showTelemetryActions = currentDest.telemetryScope != TelemetryScope.STATIC

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            Column {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                ),
                navigationIcon = {
                    if (!isExpanded) {
                        IconButton(
                            onClick = onOpenDrawer,
                            modifier = Modifier.testTag("nav_menu_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Menu,
                                contentDescription = "Abrir menu de navegação",
                                tint = ext.cyanAccent
                            )
                        }
                    }
                },
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        CleanerLogo(28.dp, Modifier.testTag("brand_logo_topbar"))
                        Spacer(modifier = Modifier.width(8.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "CL-Cleaner",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = ext.cyanAccent,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f, fill = false)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Box(
                                    modifier = Modifier
                                        .size(7.dp)
                                        .clip(CircleShape)
                                        .background(if (isPaused) ext.amberAlert else ext.cyberGreen)
                                )
                            }
                            Text(
                                text = currentDest.title,
                                style = MaterialTheme.typography.titleMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                },
                actions = {
                    if (showTelemetryActions) {
                        IconButton(
                            onClick = onTogglePause,
                            modifier = Modifier.testTag("topbar_pause_button")
                        ) {
                            Icon(
                                imageVector = if (isPaused) Icons.Rounded.PlayArrow else Icons.Rounded.Pause,
                                contentDescription = if (isPaused) "Retomar monitorização" else "Pausar monitorização",
                                tint = if (isPaused) ext.amberAlert else ext.cyanAccent
                            )
                        }
                        IconButton(
                            onClick = onRefreshNow,
                            modifier = Modifier.testTag("topbar_refresh_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Refresh,
                                contentDescription = "Atualizar agora",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            )
            if ((isPaused && showTelemetryActions) || currentDest == KernelDestination.SYSTEM) {
                val snapshot by viewModel.systemState.collectAsStateWithLifecycle()
                val lastPanelUpdate = remember(snapshot.lastUpdatedMillis) {
                    if (snapshot.lastUpdatedMillis > 0L) DateFormat.getDateTimeInstance(
                        DateFormat.SHORT, DateFormat.MEDIUM, Locale.getDefault()
                    ).format(Date(snapshot.lastUpdatedMillis)) else null
                }
                Text(
                    text = (if (currentDest == KernelDestination.SYSTEM)
                        "As informações dinâmicas podem estar desatualizadas: a coleta automática não ocorre nesta tela."
                    else "Monitorização pausada. Os dados exibidos podem estar desatualizados; atualize para recolher novas informações.") +
                        "\nÚltima atualização do painel: ${lastPanelUpdate ?: "Não disponível"}.",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.fillMaxWidth()
                        .background(ext.amberAlert.copy(alpha = 0.14f))
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .testTag("telemetry_paused_notice")
                )
            }
            }
        },
        bottomBar = {
            if (!isExpanded) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    windowInsets = WindowInsets.navigationBars,
                    tonalElevation = 4.dp
                ) {
                    BottomBarDestinations.forEach { dest ->
                        val selected = currentDest == dest
                        NavigationBarItem(
                            selected = selected,
                            onClick = { onNavigateBottom(dest) },
                            icon = {
                                Icon(
                                    imageVector = dest.icon,
                                    contentDescription = dest.title
                                )
                            },
                            label = {
                                Text(
                                    text = dest.shortLabel,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.labelSmall
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = ext.cyanAccent,
                                selectedTextColor = ext.cyanAccent,
                                indicatorColor = ext.cyanAccent.copy(alpha = 0.14f),
                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                            ),
                            modifier = Modifier.testTag("bottom_tab_${dest.route}")
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        val navToRam = remember(onNavigateTo) { { onNavigateTo(KernelDestination.RAM) } }
        val navToCpu = remember(onNavigateTo) { { onNavigateTo(KernelDestination.CPU) } }
        val navToStorage = remember(onNavigateTo) { { onNavigateTo(KernelDestination.STORAGE) } }
        val navToBattery = remember(onNavigateTo) { { onNavigateTo(KernelDestination.BATTERY) } }
        val navToSystem = remember(onNavigateTo) { { onNavigateTo(KernelDestination.SYSTEM) } }
        val navToDiagnostics = remember(onNavigateTo) { { onNavigateTo(KernelDestination.DIAGNOSTICS) } }
        val navToCreator = remember(onNavigateTo) { { onNavigateTo(KernelDestination.CREATOR) } }

        NavHost(
            navController = navController,
            startDestination = KernelDestination.OVERVIEW.route,
            enterTransition = { fadeIn(animationSpec = tween(95)) },
            exitTransition = { fadeOut(animationSpec = tween(75)) },
            popEnterTransition = { fadeIn(animationSpec = tween(95)) },
            popExitTransition = { fadeOut(animationSpec = tween(75)) },
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            composable(KernelDestination.OVERVIEW.route) {
                val systemState by viewModel.systemState.collectAsStateWithLifecycle()
                val currentStorage = rememberCurrentStorage(systemState.storage)
                DashboardScreen(
                    state = systemState.copy(storage = currentStorage),
                    isMonitoringPaused = isPaused,
                    onNavigateToRam = navToRam,
                    onNavigateToCpu = navToCpu,
                    onNavigateToStorage = navToStorage,
                    onNavigateToBattery = navToBattery,
                    onNavigateToSystem = navToSystem,
                    onNavigateToDiagnostics = navToDiagnostics
                )
            }
            composable(KernelDestination.RAM.route) {
                val systemState by viewModel.systemState.collectAsStateWithLifecycle()
                RamScreen(state = systemState)
            }
            composable(KernelDestination.CPU.route) {
                val systemState by viewModel.systemState.collectAsStateWithLifecycle()
                CpuScreen(state = systemState)
            }
            composable(KernelDestination.STORAGE.route) {
                val systemState by viewModel.systemState.collectAsStateWithLifecycle()
                val currentStorage = rememberCurrentStorage(systemState.storage)
                StorageScreen(state = systemState.copy(storage = currentStorage))
            }
            composable(KernelDestination.BATTERY.route) {
                val systemState by viewModel.systemState.collectAsStateWithLifecycle()
                BatteryScreen(state = systemState)
            }
            composable(KernelDestination.SYSTEM.route) {
                val systemState by viewModel.systemState.collectAsStateWithLifecycle()
                AndroidSystemScreen(
                    state = systemState,
                    onShowMessage = onShowMessage
                )
            }
            composable(KernelDestination.DIAGNOSTICS.route) {
                val systemState by viewModel.systemState.collectAsStateWithLifecycle()
                val diagnosticState by viewModel.diagnosticState.collectAsStateWithLifecycle()
                val benchmarkState by viewModel.benchmarkState.collectAsStateWithLifecycle()
                DiagnosticsScreen(
                    state = systemState,
                    diagnosticState = diagnosticState,
                    benchmarkState = benchmarkState,
                    isMonitoringPaused = isPaused,
                    onRunDiagnostics = viewModel::runDiagnostics,
                    onRunBenchmark = viewModel::runBenchmark,
                    onToggleMonitoring = viewModel::toggleMonitoringPaused,
                    onNavigateToRam = navToRam,
                    onNavigateToCpu = navToCpu,
                    onNavigateToStorage = navToStorage,
                    onBuildReport = viewModel::buildDeviceReport,
                    onShowMessage = onShowMessage
                )
            }
            composable(KernelDestination.CREATOR.route) {
                CreatorDashboardScreen(
                    onShowMessage = onShowMessage
                )
            }
            composable(KernelDestination.SETTINGS.route) {
                val preferences by viewModel.preferences.collectAsStateWithLifecycle()
                val updateCheckResult by viewModel.updateCheckResult.collectAsStateWithLifecycle()
                val backupState by viewModel.backupState.collectAsStateWithLifecycle()
                SettingsScreen(
                    preferences = preferences,
                    updateCheckResult = updateCheckResult,
                    onToggleDarkMode = viewModel::setDarkMode,
                    onSelectSamplingInterval = viewModel::setSamplingInterval,
                    onSaveUpdateServiceUrl = viewModel::setUpdateServiceUrl,
                    onCheckUpdates = viewModel::checkForUpdates,
                    onClearPreferences = viewModel::clearAllPreferences,
                    onNavigateToCreator = navToCreator,
                    onShowMessage = onShowMessage,
                    backupState = backupState,
                    onExportBackup = viewModel::exportBackup,
                    onInspectBackup = viewModel::inspectBackup,
                    onConfirmBackup = viewModel::confirmBackupImport,
                    onCancelBackup = viewModel::cancelBackupImport
                )
            }
        }
    }
}
