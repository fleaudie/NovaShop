package com.fleaudie.novashop.feature.settings
import com.fleaudie.novashop.domain.model.Appearance
sealed interface SettingsAction {
    data class SelectAppearance(val value: Appearance): SettingsAction
    data object Retry: SettingsAction
}
