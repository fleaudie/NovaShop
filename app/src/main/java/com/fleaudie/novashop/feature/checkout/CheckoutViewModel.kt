package com.fleaudie.novashop.feature.checkout
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fleaudie.novashop.domain.model.CheckoutTotals
import com.fleaudie.novashop.domain.repository.BagRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
@HiltViewModel class CheckoutViewModel @Inject constructor(private val repository: BagRepository, private val orders: com.fleaudie.novashop.domain.repository.OrderRepository, private val accountRepository: com.fleaudie.novashop.domain.repository.AccountRepository): ViewModel() {
    private val mutable = MutableStateFlow(CheckoutUiState())
    val state = mutable.asStateFlow()
    private var account = com.fleaudie.novashop.domain.model.Account()
    private var addressTouched = false
    private fun defaults(): com.fleaudie.novashop.domain.model.DeliveryAddress = account.addresses.firstOrNull { it.primary }?.address ?: com.fleaudie.novashop.domain.model.DeliveryAddress(name = account.profile.name, email = account.profile.email)
    fun prepare() { if (!addressTouched && mutable.value.receipt == null && !mutable.value.review) mutable.update { it.copy(address = defaults()) } }
    private var observer: Job? = null
    init { observe(); viewModelScope.launch {
        try { accountRepository.observe().collect { value -> account = value; mutable.update { it.copy(savedAddresses = value.addresses) }; prepare() } }
        catch (e: CancellationException) { throw e } catch (_: Exception) { mutable.update { it.copy(accountError = "Saved addresses unavailable. Enter your address manually.") } }
    } }
    private fun observe() {
        observer?.cancel()
        observer = viewModelScope.launch {
            mutable.update { it.copy(loading = true, error = null) }
            try { repository.observe().collect { rows -> mutable.update { it.copy(items = rows, loading = false, review = it.review && it.items == rows) } } }
            catch (e: CancellationException) { throw e }
            catch (_: Exception) { mutable.update { it.copy(loading = false, error = "Could not load your bag.", review = false) } }
        }
    }
    private fun place() {
        val s = mutable.value
        if (s.submitting || !s.review || !s.stockValid || s.loading || s.error != null || s.address.errors().isNotEmpty()) return
        mutable.update { it.copy(submitting = true, orderError = null) }
        viewModelScope.launch {
            try {
                val receipt = orders.place(s.items, s.address, s.delivery, s.payment, s.promoApplied)
                addressTouched = false
                mutable.value = CheckoutUiState(loading = false, receipt = receipt, savedAddresses = account.addresses)
            } catch (e: CancellationException) { throw e }
            catch (e: com.fleaudie.novashop.domain.model.OrderValidationException) {
                mutable.update { it.copy(submitting = false, review = false, orderError = e.message) }
            } catch (_: Exception) {
                mutable.update { it.copy(submitting = false, orderError = "Could not verify or place your order. Check your connection and try again.") }
            }
        }
    }
    fun onAction(action: CheckoutAction) {
        if (mutable.value.submitting) return
        if (action == CheckoutAction.PlaceOrder) { place(); return }
        if (action == CheckoutAction.DismissReceipt) { mutable.update { it.copy(receipt = null) }; return }
        if (action == CheckoutAction.Retry) { observe(); return }
        if (action is CheckoutAction.Address || action is CheckoutAction.SelectAddress || action == CheckoutAction.ManualAddress) addressTouched = true
        mutable.update { s -> when (action) {
            is CheckoutAction.SelectAddress -> s.copy(address = action.value.address, validate = false, review = false)
            CheckoutAction.ManualAddress -> s.copy(address = com.fleaudie.novashop.domain.model.DeliveryAddress(name = account.profile.name, email = account.profile.email), validate = false, review = false)
            is CheckoutAction.Address -> s.copy(address = s.address.change(action.field, action.value.take(200)))
            is CheckoutAction.Delivery -> s.copy(delivery = action.value)
            is CheckoutAction.Payment -> s.copy(payment = action.value)
            is CheckoutAction.Promo -> s.copy(promoInput = action.value.take(32), promoError = null)
            CheckoutAction.ApplyPromo -> if (s.promoInput.trim().equals(CheckoutTotals.PROMO, true)) s.copy(promoApplied = true, promoError = null) else s.copy(promoApplied = false, promoError = "This code is not valid.")
            CheckoutAction.RemovePromo -> s.copy(promoApplied = false, promoInput = "", promoError = null)
            CheckoutAction.Review -> s.copy(validate = true, review = s.address.errors().isEmpty() && s.stockValid && !s.loading && s.error == null)
            CheckoutAction.Edit -> s.copy(review = false)
            CheckoutAction.Retry, CheckoutAction.PlaceOrder, CheckoutAction.DismissReceipt -> s
        } }
    }
}
