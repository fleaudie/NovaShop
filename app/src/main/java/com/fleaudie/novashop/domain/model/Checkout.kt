package com.fleaudie.novashop.domain.model

import kotlin.math.roundToLong

enum class DeliveryMethod { Standard, Express }
enum class DemoPayment { DemoCard, PayOnDelivery }
enum class AddressField { Name, Email, Street, City, PostalCode, Country }
data class DeliveryAddress(val name: String = "", val email: String = "", val street: String = "", val city: String = "", val postalCode: String = "", val country: String = "") {
    fun value(field: AddressField): String = when (field) {
        AddressField.Name -> name; AddressField.Email -> email; AddressField.Street -> street
        AddressField.City -> city; AddressField.PostalCode -> postalCode; AddressField.Country -> country
    }
    fun change(field: AddressField, value: String): DeliveryAddress = when (field) {
        AddressField.Name -> copy(name = value); AddressField.Email -> copy(email = value); AddressField.Street -> copy(street = value)
        AddressField.City -> copy(city = value); AddressField.PostalCode -> copy(postalCode = value); AddressField.Country -> copy(country = value)
    }
    fun errors(): Map<AddressField, String> = AddressField.entries.mapNotNull { field ->
        val text = value(field).trim()
        val error = when {
            text.isBlank() -> "Required"
            field == AddressField.Email && !Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$").matches(text) -> "Enter a valid email"
            field == AddressField.Street && text.length < 5 -> "Enter a complete street address"
            field == AddressField.PostalCode && !Regex("[A-Za-z0-9 -]{3,12}").matches(text) -> "Enter a valid postal code"
            else -> null
        }
        error?.let { field to it }
    }.toMap()
}
data class CheckoutTotals(val subtotal: Long, val productDiscount: Long, val promoDiscount: Long, val shipping: Long) {
    val total get() = subtotal - productDiscount - promoDiscount + shipping
    companion object {
        const val PROMO = "NOVA10"
        fun from(items: List<BagItem>, promo: Boolean, delivery: DeliveryMethod): CheckoutTotals {
            val bag = BagTotals.from(items)
            val net = bag.subtotal - bag.discount
            val saving = if (promo) (net * 0.10).roundToLong() else 0L
            val shipping = when {
                items.isEmpty() -> 0L
                delivery == DeliveryMethod.Express -> 999L
                net - saving >= 7500 -> 0L
                else -> 499L
            }
            return CheckoutTotals(bag.subtotal, bag.discount, saving, shipping)
        }
    }
}
