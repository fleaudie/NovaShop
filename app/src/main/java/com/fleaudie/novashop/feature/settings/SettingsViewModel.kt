package com.fleaudie.novashop.feature.settings
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fleaudie.novashop.data.local.NovaPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.io.IOException

@HiltViewModel
class SettingsViewModel @Inject constructor(private val preferences: NovaPreferences): ViewModel() {
    private val mutable = MutableStateFlow(SettingsUiState())
    val state = mutable.asStateFlow()
    private var observer: Job? = null
    init { observe() }
    private fun observe() {
        observer?.cancel()
        mutable.update { it.copy(loading = true, error = null) }
        observer = viewModelScope.launch {
            preferences.appearance.catch { e ->
                if (e !is IOException) throw e
                mutable.update { it.copy(loading = false, error = "Could not read appearance preference.") }
            }.collect { value -> mutable.update { it.copy(appearance = value, loading = false) } }
        }
    }
    fun action(action: SettingsAction) {
        when(action) {
            SettingsAction.Retry -> if (!mutable.value.saving) observe()
            is SettingsAction.SelectAppearance -> {
                if (mutable.value.saving || mutable.value.loading) return
                mutable.update { it.copy(saving = true, error = null) }
                viewModelScope.launch {
                    try { preferences.setAppearance(action.value); mutable.update { it.copy(appearance = action.value) } }
                    catch (e: IOException) { mutable.update { it.copy(error = "Could not save appearance. Please retry.") } }
                    finally { mutable.update { it.copy(saving = false) } }
                }
            }
        }
    }
}
