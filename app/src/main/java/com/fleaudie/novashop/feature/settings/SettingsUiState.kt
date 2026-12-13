package com.fleaudie.novashop.feature.settings
import com.fleaudie.novashop.domain.model.Appearance

data class SettingsUiState(val appearance: Appearance = Appearance.SYSTEM, val loading: Boolean = true, val saving: Boolean = false, val error: String? = null)
