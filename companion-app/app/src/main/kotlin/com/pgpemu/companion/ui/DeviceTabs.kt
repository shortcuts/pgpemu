package com.pgpemu.companion.ui

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.annotation.RequiresApi
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pgpemu.companion.BuildConfig
import com.pgpemu.companion.R
import com.pgpemu.companion.ui.theme.ThemeMode
import com.pgpemu.companion.ui.theme.ThemeViewModel

enum class DeviceTab(
    @StringRes val label: Int,
) {
    Dashboard(R.string.tab_dashboard),
    Settings(R.string.section_settings),
    Diagnostics(R.string.section_diagnostics),
    About(R.string.tab_about),
}

internal const val WIKI = "https://pgpemu.shrtcts.fr"

@Composable
internal fun DeviceTabBar(
    selected: DeviceTab,
    onSelect: (DeviceTab) -> Unit,
) {
    NavigationBar {
        DeviceTab.entries.forEach {
            NavigationBarItem(
                selected = it == selected,
                onClick = { onSelect(it) },
                icon = {},
                label = { Text(stringResource(it.label)) },
                alwaysShowLabel = true,
            )
        }
    }
}

@Composable
private fun TabList(content: androidx.compose.foundation.lazy.LazyListScope.() -> Unit) =
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        content = content,
    )

@Composable
internal fun DashboardTab(
    uiState: DeviceUiState,
    viewModel: DeviceViewModel,
) = TabList {
    val crash = uiState.crashReport
    val info = uiState.deviceInfo
    if (uiState.crashSupported && crash != null && info != null) {
        item { CrashReportSection(crash, info, onDismiss = viewModel::dismissCrashReport) }
    }
    item { StatusSection(uiState.status) }
    item {
        DeviceProfilesSection(
            profiles = uiState.profiles,
            knownDevices = if (uiState.profilePhoneSupported) uiState.knownDevices else emptyList(),
            maxConnections = uiState.settings.maxConnections,
            onToggleAutospin = viewModel::toggleAutospin,
            onCycleCatchMode = viewModel::cycleCatchMode,
        )
    }
    if (uiState.eventsSupported) {
        item { ActivityFeedSection(uiState.activity, onClear = viewModel::clearActivity) }
    }
    item { DisconnectRow(onDisconnect = viewModel::disconnect) }
}

@Composable
internal fun SettingsTab(
    uiState: DeviceUiState,
    viewModel: DeviceViewModel,
) = TabList {
    item {
        SettingsSection(
            status = uiState.status,
            settings = uiState.settings,
            onToggleAdvertising = viewModel::toggleAdvertising,
            onToggleStatusLed = viewModel::toggleStatusLed,
            onSetMaxConnections = viewModel::setMaxConnections,
            onCycleLogLevel = viewModel::cycleLogLevel,
        )
    }
    if (uiState.knownDevicesSupported) {
        item {
            KnownDevicesSection(
                devices = uiState.knownDevices,
                lifetime = uiState.knownLifetime,
                onRename = viewModel::renameKnownDevice,
                onForget = viewModel::requestForgetKnownDevice,
                onResetStats = viewModel::requestResetLifetimeStats,
            )
        }
    }
    item { GameMonitorSection() }
    item { PairingAssistantSection() }
}

@Composable
internal fun DiagnosticsTab(
    uiState: DeviceUiState,
    viewModel: DeviceViewModel,
) = TabList {
    item {
        DiagnosticsSection(
            diagnostics = uiState.diagnostics,
            info = uiState.deviceInfo,
            onRefreshStats = viewModel::refreshRuntimeStats,
            onRefreshTasks = viewModel::refreshTaskList,
            onRefreshClientStates = viewModel::refreshClientStates,
            onDisconnectAll = viewModel::disconnectAllClients,
        )
    }
    item {
        DangerZoneSection(
            onForgetPairings = viewModel::requestForgetPairings,
            onResetSecrets = viewModel::requestResetSecrets,
            onRestart = viewModel::requestRestart,
        )
    }
}

@Composable
internal fun AboutTab(
    uiState: DeviceUiState,
    viewModel: DeviceViewModel,
) = TabList {
    item { DeviceInfoSection(uiState.deviceInfo, uiState.firmwareOutdated) }
    if (uiState.otaSupported) {
        item {
            OtaSection(
                progress = uiState.otaProgress,
                isBusy = uiState.isBusy,
                onPickingFile = viewModel::setPickingFile,
                onPicked = viewModel::requestFirmwareUpdate,
            )
        }
    }
    item { AboutLinksSection() }
}

@Composable
private fun AboutLinksSection(themeViewModel: ThemeViewModel = hiltViewModel()) {
    val context = LocalContext.current
    val themeMode by themeViewModel.mode.collectAsStateWithLifecycle()
    val links =
        listOf(
            R.string.about_link_wiki to WIKI,
            R.string.about_link_troubleshooting to "$WIKI/troubleshooting.html",
            R.string.about_link_privacy to "$WIKI/privacy.html",
            R.string.about_link_acknowledgements to "$WIKI/acknowledgements.html",
            R.string.about_link_issues to "https://github.com/shortcuts/pgpemu/issues",
        )
    SectionCard(title = stringResource(R.string.section_about_links)) {
        LabeledValue(stringResource(R.string.about_app_version), BuildConfig.VERSION_NAME)
        TextRow(
            stringResource(R.string.about_theme, stringResource(themeMode.label)),
            onClick = themeViewModel::cycle,
            isLast = false,
        )
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            TextRow(stringResource(R.string.about_link_language), onClick = context::openLanguageSettings, isLast = false)
        }
        links.forEachIndexed { i, (label, url) ->
            TextRow(stringResource(label), onClick = { context.open(url) }, isLast = i == links.lastIndex)
        }
    }
}

@get:StringRes
private val ThemeMode.label
    get() =
        when (this) {
            ThemeMode.System -> R.string.theme_system
            ThemeMode.Light -> R.string.theme_light
            ThemeMode.Dark -> R.string.theme_dark
        }

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
private fun Context.openLanguageSettings() =
    startActivity(Intent(Settings.ACTION_APP_LOCALE_SETTINGS, Uri.fromParts("package", packageName, null)))

private fun Context.open(url: String) = startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
