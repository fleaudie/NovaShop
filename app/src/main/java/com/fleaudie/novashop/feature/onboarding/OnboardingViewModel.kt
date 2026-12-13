package com.fleaudie.novashop.feature.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fleaudie.novashop.data.local.NovaPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.io.IOException

@HiltViewModel
class OnboardingViewModel @Inject constructor(private val preferences: NovaPreferences) : ViewModel() {
    private val retry = MutableStateFlow(0)
    private val _error = MutableStateFlow(false)
    val error = _error.asStateFlow()
    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val seen: StateFlow<Boolean?> = retry.flatMapLatest {
        preferences.onboardingSeen.map<Boolean, Boolean?> { it }.catch { e ->
            if (e is IOException) { _error.value = true; emit(null) } else throw e
        }
    }.stateIn(viewModelScope, SharingStarted.Eagerly, null)
    fun retry() { _error.value = false; retry.update { it + 1 } }
    fun finish() { viewModelScope.launch {
        try { preferences.completeOnboarding(); _error.value = false }
        catch (e: IOException) { _error.value = true }
    } }
}
