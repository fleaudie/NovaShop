package com.fleaudie.novashop.feature.checkout
import com.fleaudie.novashop.domain.model.*
sealed interface CheckoutAction {
    data class SelectAddress(val value: SavedAddress): CheckoutAction
    data object ManualAddress: CheckoutAction
    data class Address(val field: AddressField, val value: String): CheckoutAction
    data class Delivery(val value: DeliveryMethod): CheckoutAction
    data class Payment(val value: DemoPayment): CheckoutAction
    data class Promo(val value: String): CheckoutAction
    data object ApplyPromo: CheckoutAction
    data object RemovePromo: CheckoutAction
    data object Review: CheckoutAction
    data object Edit: CheckoutAction
    data object PlaceOrder: CheckoutAction
    data object DismissReceipt: CheckoutAction
    data object Retry: CheckoutAction
}
