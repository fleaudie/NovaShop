package com.fleaudie.novashop.feature.settings
import androidx.compose.runtime.*
import androidx.lifecycle.compose.collectAsStateWithLifecycle
@Composable fun SettingsRoute(model: SettingsViewModel, back: () -> Unit, about: () -> Unit, privacy: () -> Unit) {
    val state by model.state.collectAsStateWithLifecycle()
    SettingsScreen(state, model::action, back, about, privacy)
}
