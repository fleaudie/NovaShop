package com.fleaudie.novashop.feature.bag
import androidx.lifecycle.*
import com.fleaudie.novashop.domain.repository.BagRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
@HiltViewModel class BagViewModel @Inject constructor(private val repository: BagRepository): ViewModel() {
    private val mutable = MutableStateFlow(BagUiState())
    val state = mutable.asStateFlow()
    private var observer: Job? = null
    init { observe() }
    private fun observe() {
        observer?.cancel()
        observer = viewModelScope.launch {
            mutable.update { it.copy(loading = true, readError = false, error = null) }
            try { repository.observe().collect { rows -> mutable.update { it.copy(items = rows, loading = false, readError = false) } } }
            catch (e: CancellationException) { throw e }
            catch (_: Exception) { mutable.update { it.copy(loading = false, readError = true, error = "Could not read your bag.") } }
        }
    }
    fun onAction(action: BagAction) {
        if (action == BagAction.Retry) { observe(); return }
        if (state.value.busy || state.value.readError) return
        mutable.update { it.copy(busy = true, error = null) }
        viewModelScope.launch {
            try { when (action) {
                is BagAction.Change -> repository.change(action.id, action.delta)
                is BagAction.Remove -> repository.remove(action.id)
                BagAction.Retry -> Unit
            } } catch (e: CancellationException) { throw e }
            catch (e: IllegalArgumentException) { mutable.update { it.copy(error = e.message) } }
            catch (_: Exception) { mutable.update { it.copy(error = "Could not update your bag. Try again.") } }
            finally { mutable.update { it.copy(busy = false) } }
        }
    }
}
