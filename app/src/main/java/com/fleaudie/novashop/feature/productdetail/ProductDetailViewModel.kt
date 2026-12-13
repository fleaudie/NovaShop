package com.fleaudie.novashop.feature.productdetail
import androidx.lifecycle.*
import androidx.navigation.toRoute
import com.fleaudie.novashop.core.navigation.ProductDetails
import com.fleaudie.novashop.domain.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

@HiltViewModel class ProductDetailViewModel @Inject constructor(savedStateHandle: SavedStateHandle, private val repository: ProductRepository, private val bag: com.fleaudie.novashop.domain.repository.BagRepository, private val engagement: com.fleaudie.novashop.domain.repository.EngagementRepository): ViewModel() {
    private val id = savedStateHandle.toRoute<ProductDetails>().id
    private val mutable = MutableStateFlow(ProductDetailUiState())
    val state = mutable.asStateFlow()
    private var job: Job? = null
    init {
        viewModelScope.launch { engagement.favorites().collect { rows -> mutable.update { it.copy(saved = rows.map { p -> p.id }.toSet()) } } }
        viewModelScope.launch { combine(repository.observeProducts(), state.map { it.detail?.product?.category }.distinctUntilChanged()) { products, category -> products.filter { it.id != id && it.category == category }.take(10) }.collect { related -> mutable.update { it.copy(related = related) } } }
        viewModelScope.launch { state.map { it.detail?.product }.filterNotNull().distinctUntilChangedBy { it.id }.collect { product -> try { engagement.viewed(product) } catch (e: CancellationException) { throw e } catch (_: Exception) { } } }
        load()
    }
    fun onAction(action: ProductDetailAction) { when (action) {
        ProductDetailAction.AddToBag -> {
            val detail = state.value.detail ?: return
            if (state.value.bagBusy || detail.stock <= 0) return
            mutable.update { it.copy(bagBusy = true, bagMessage = null) }
            viewModelScope.launch {
                try { bag.add(detail); mutable.update { it.copy(bagMessage = "Added to your bag.") } }
                catch (e: CancellationException) { throw e }
                catch (e: IllegalArgumentException) { mutable.update { it.copy(bagMessage = e.message) } }
                catch (_: Exception) { mutable.update { it.copy(bagMessage = "Could not add item. Try again.") } }
                finally { mutable.update { it.copy(bagBusy = false) } }
            }
        }
        ProductDetailAction.Retry -> load()
        is ProductDetailAction.Toggle -> viewModelScope.launch { try { engagement.toggle(action.product); mutable.update { it.copy(engagementError = false) } } catch (e: CancellationException) { throw e } catch (_: Exception) { mutable.update { it.copy(engagementError = true) } } }
    } }
    private fun load() {
        if (job?.isActive == true) return
        job = viewModelScope.launch {
            mutable.update { it.copy(loading = true, error = false) }
            try { repository.cachedDetail(id)?.let { detail -> mutable.update { it.copy(detail = detail) } } } catch (e: CancellationException) { throw e } catch (_: Exception) { }
            try { val detail = repository.refreshDetail(id); mutable.update { it.copy(detail = detail, loading = false, error = false) } }
            catch (e: CancellationException) { throw e }
            catch (_: Exception) { mutable.update { it.copy(loading = false, error = true) } }
        }
    }
}
