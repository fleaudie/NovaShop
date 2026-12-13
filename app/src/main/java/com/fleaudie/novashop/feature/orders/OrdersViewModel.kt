package com.fleaudie.novashop.feature.orders
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fleaudie.novashop.domain.model.*
import com.fleaudie.novashop.domain.repository.OrderRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

data class OrdersUiState(val orders: List<OrderRecord> = emptyList(), val loading: Boolean = true, val error: String? = null, val filter: OrderStatus? = null, val busy: Boolean = false, val message: String? = null, val reordered: Boolean = false)
sealed interface OrdersAction {
    data class Filter(val status: OrderStatus?): OrdersAction
    data class Cancel(val id: String): OrdersAction
    data class Reorder(val order: OrderRecord): OrdersAction
    data object Retry: OrdersAction
    data object ClearMessage: OrdersAction
}
@HiltViewModel class OrdersViewModel @Inject constructor(private val repository: OrderRepository): ViewModel() {
    private val mutable = MutableStateFlow(OrdersUiState())
    val state = mutable.asStateFlow()
    private var observation: Job? = null
    init { observe() }
    private fun observe() {
        observation?.cancel()
        mutable.update { it.copy(loading = true, error = null) }
        observation = viewModelScope.launch {
            repository.observe().catch { mutable.update { it.copy(loading = false, error = "Could not load orders.") } }.collect { rows -> mutable.update { it.copy(orders = rows, loading = false, error = null) } }
        }
    }
    fun onAction(action: OrdersAction) {
        when(action) {
            is OrdersAction.Filter -> mutable.update { it.copy(filter = action.status) }
            OrdersAction.Retry -> observe()
            OrdersAction.ClearMessage -> mutable.update { it.copy(message = null, reordered = false) }
            else -> {
                if (mutable.value.busy) return
                mutable.update { it.copy(busy = true, message = null) }
                viewModelScope.launch {
                    try {
                        when(action) {
                            is OrdersAction.Cancel -> repository.cancel(action.id)
                            is OrdersAction.Reorder -> repository.reorder(action.order)
                            else -> Unit
                        }
                        mutable.update { it.copy(message = if (action is OrdersAction.Cancel) "Order cancelled." else "Items added at current prices.", reordered = action is OrdersAction.Reorder) }
                    } catch (e: CancellationException) { throw e }
                    catch (e: Exception) { mutable.update { it.copy(message = if (e is IllegalArgumentException || e is IllegalStateException) e.message ?: "Action unavailable." else "Could not complete action. Check your connection and retry.") } }
                    finally { mutable.update { it.copy(busy = false) } }
                }
            }
        }
    }
}
