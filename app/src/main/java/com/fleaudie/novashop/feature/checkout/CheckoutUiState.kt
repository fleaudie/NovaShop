package com.fleaudie.novashop.feature.checkout
import com.fleaudie.novashop.domain.model.*
data class CheckoutUiState(
    val items: List<BagItem> = emptyList(), val loading: Boolean = true, val error: String? = null,
    val address: DeliveryAddress = DeliveryAddress(), val delivery: DeliveryMethod = DeliveryMethod.Standard,
    val payment: DemoPayment = DemoPayment.DemoCard, val promoInput: String = "", val promoApplied: Boolean = false,
    val submitting: Boolean = false, val orderError: String? = null, val receipt: OrderReceipt? = null,
    val savedAddresses: List<SavedAddress> = emptyList(), val accountError: String? = null,
    val promoError: String? = null, val validate: Boolean = false, val review: Boolean = false
) {
    val totals get() = CheckoutTotals.from(items, promoApplied, delivery)
    val addressErrors get() = if (validate) address.errors() else emptyMap()
    val stockValid get() = items.isNotEmpty() && items.all { it.quantity in 1..it.stock }
}
