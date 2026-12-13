package com.fleaudie.novashop.feature.saved

import androidx.lifecycle.*
import com.fleaudie.novashop.domain.repository.EngagementRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

@HiltViewModel
class SavedViewModel @Inject constructor(private val repository: EngagementRepository): ViewModel() {
    private val mutable = MutableStateFlow(SavedUiState())
    val state = mutable.asStateFlow()
    private var observation: Job? = null
    init { observe() }
    private fun observe() {
        observation?.cancel()
        observation = viewModelScope.launch {
            mutable.update { it.copy(loading = true, error = false) }
            repository.favorites().catch { mutable.update { it.copy(loading = false, error = true) } }
                .collect { rows -> mutable.update { it.copy(products = rows, loading = false, error = false) } }
        }
    }
    fun onAction(action: SavedAction) {
        when (action) {
            SavedAction.Retry -> observe()
            is SavedAction.Toggle -> viewModelScope.launch {
                try { repository.toggle(action.product); mutable.update { it.copy(error = false) } }
                catch (e: CancellationException) { throw e }
                catch (_: Exception) { mutable.update { it.copy(error = true) } }
            }
        }
    }
}
