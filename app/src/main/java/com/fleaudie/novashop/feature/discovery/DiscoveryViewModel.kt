package com.fleaudie.novashop.feature.discovery
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fleaudie.novashop.domain.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.*

@HiltViewModel
class DiscoveryViewModel @Inject constructor(private val repository: ProductRepository, private val engagement: com.fleaudie.novashop.domain.repository.EngagementRepository): ViewModel() {
    private val mutable = MutableStateFlow(DiscoveryUiState())
    val state = mutable.asStateFlow()
    private var refreshing = false
    init {
        viewModelScope.launch { engagement.favorites().collect { rows -> mutable.update { it.copy(saved = rows.map { p -> p.id }.toSet()) } } }
        viewModelScope.launch { engagement.recent().collect { rows -> mutable.update { it.copy(recent = rows) } } }
        viewModelScope.launch { repository.observeProducts().catch { mutable.update { it.copy(error = true, loading = false) } }.collect { products -> mutable.update { it.copy(all = products) } } }
        refresh()
    }
    private fun refresh() {
        if (refreshing) return
        refreshing = true
        mutable.update { it.copy(loading = true, error = false) }
        viewModelScope.launch {
            try { repository.refresh() } catch (e: CancellationException) { throw e } catch (e: Exception) { mutable.update { it.copy(error = true) } } finally { refreshing = false; mutable.update { it.copy(loading = false) } }
        }
    }
    fun onAction(action: DiscoveryAction) {
        if (action == DiscoveryAction.Refresh) { refresh(); return }
        if (action is DiscoveryAction.Favorite) {
            val product = (mutable.value.all + mutable.value.recent).firstOrNull { it.id == action.id } ?: return
            viewModelScope.launch { try { engagement.toggle(product); mutable.update { it.copy(engagementError = false) } } catch (e: CancellationException) { throw e } catch (_: Exception) { mutable.update { it.copy(engagementError = true) } } }
            return
        }
        mutable.update { s -> when(action) {
            is DiscoveryAction.Query -> s.copy(query = action.value, limit = 20)
            is DiscoveryAction.Category -> s.copy(category = action.value, limit = 20)
            is DiscoveryAction.Sort -> s.copy(sort = action.value, limit = 20)
            is DiscoveryAction.Favorite -> s
            DiscoveryAction.More -> s.copy(limit = s.limit + 20)
            DiscoveryAction.Refresh -> s
        } }
    }
}
