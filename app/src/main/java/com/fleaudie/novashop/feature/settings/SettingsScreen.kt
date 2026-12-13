package com.fleaudie.novashop.feature.settings
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import com.fleaudie.novashop.domain.model.Appearance

@Composable fun SettingsScreen(state: SettingsUiState, action: (SettingsAction) -> Unit, back: () -> Unit, about: () -> Unit, privacy: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SettingsHeader("Settings", back)
        Text("Make NovaShop feel like yours.", color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text("APPEARANCE", letterSpacing = 2.sp, style = MaterialTheme.typography.labelMedium)
        OutlinedCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(8.dp).selectableGroup()) {
                Appearance.entries.forEachIndexed { index, option ->
                    if (index > 0) HorizontalDivider(Modifier.padding(horizontal = 12.dp))
                    val selected = state.appearance == option
                    Row(Modifier.fillMaxWidth().selectable(selected = selected, enabled = !state.loading && !state.saving && state.error == null, role = Role.RadioButton, onClick = { action(SettingsAction.SelectAppearance(option)) }).padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Icon(when(option) { Appearance.SYSTEM -> Icons.Outlined.Settings; Appearance.LIGHT -> Icons.Outlined.LightMode; Appearance.DARK -> Icons.Outlined.DarkMode }, null, tint = MaterialTheme.colorScheme.primary)
                        Column(Modifier.weight(1f)) {
                            Text(option.label, style = MaterialTheme.typography.titleMedium)
                            Text(when(option) { Appearance.SYSTEM -> "Follow device appearance"; Appearance.LIGHT -> "A bright, clean canvas"; Appearance.DARK -> "A softer evening palette" }, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        RadioButton(selected, onClick = null)
                    }
                }
            }
        }
        if (state.loading || state.saving) LinearProgressIndicator(Modifier.fillMaxWidth())
        state.error?.let { Text(it, color = MaterialTheme.colorScheme.error); TextButton(onClick = { action(SettingsAction.Retry) }) { Text("Retry") } }
        Text("INFORMATION", letterSpacing = 2.sp, style = MaterialTheme.typography.labelMedium)
        SettingsLink("Privacy & data", "How your demo account works", privacy)
        SettingsLink("About NovaShop", "Version and project information", about)
        Text("NOVA / THE EVERYDAY EDIT", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
    }
}
@Composable private fun SettingsHeader(title: String, back: () -> Unit) {
    IconButton(onClick = back) { Icon(Icons.Outlined.ArrowBack, "Back") }
    Text("THE PERSONAL EDIT", letterSpacing = 2.sp, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
    Text(title, style = MaterialTheme.typography.headlineLarge)
}
@Composable private fun SettingsLink(title: String, subtitle: String, click: () -> Unit) {
    OutlinedCard(onClick = click, modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) { Text(title, style = MaterialTheme.typography.titleMedium); Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant) }
            Icon(Icons.Outlined.ChevronRight, null)
        }
    }
}
@Composable fun InformationScreen(privacy: Boolean, back: () -> Unit) {
    val context = LocalContext.current
    val version = androidx.compose.runtime.remember(context) { context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: "Unknown" }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SettingsHeader(if (privacy) "Privacy & data" else "About NovaShop", back)
        if (privacy) {
            InfoCard("Your local account", "Profile, saved addresses, shopping bag, favorites and demo orders are stored in the app's local database. Appearance preferences are stored locally. Android backup may retain app data depending on device settings.")
            InfoCard("Product discovery", "Product information and images are requested from remote services including DummyJSON. NovaShop does not submit your local profile or delivery address to a checkout server.")
            InfoCard("Demo payments", "No real payment is processed. Do not enter real payment credentials. Orders and order statuses are local demonstrations.")
            InfoCard("Managing your data", "Edit your profile and remove saved addresses from your account. Clearing app storage in Android settings removes local app data, including orders and preferences.")
        } else {
            Surface(shape = MaterialTheme.shapes.large, color = MaterialTheme.colorScheme.secondaryContainer, modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(28.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("nova.shop", style = MaterialTheme.typography.displaySmall)
                    Text("The everyday edit", style = MaterialTheme.typography.titleLarge)
                    Text("Version $version", style = MaterialTheme.typography.labelLarge)
                }
            }
            InfoCard("Designed for discovery", "A modern Android shopping experience built with Kotlin and Jetpack Compose, powered by the DummyJSON product catalog.")
            InfoCard("Portfolio demonstration", "NovaShop is a demo application. Purchases, payments and order fulfillment are not real commercial transactions.")
        }
    }
}
@Composable private fun InfoCard(title: String, body: String) {
    OutlinedCard(Modifier.fillMaxWidth()) { Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) { Text(title, style = MaterialTheme.typography.titleMedium); Text(body, style = MaterialTheme.typography.bodyMedium) } }
}
