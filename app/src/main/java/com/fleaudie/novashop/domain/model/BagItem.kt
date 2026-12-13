package com.fleaudie.novashop.domain.model

data class BagItem(val id: Int, val title: String, val thumbnail: String, val unitCents: Long, val discountPercent: Double, val stock: Int, val quantity: Int) {
    val subtotal get() = unitCents * quantity
    val discount get() = kotlin.math.round(unitCents * discountPercent.coerceIn(0.0, 100.0) / 100).toLong() * quantity
}
data class BagTotals(val subtotal: Long, val discount: Long, val shipping: Long) {
    val total get() = subtotal - discount + shipping
    companion object {
        fun from(items: List<BagItem>): BagTotals {
            val subtotal = items.sumOf { it.subtotal }
            val discount = items.sumOf { it.discount }
            return BagTotals(subtotal, discount, if (items.isEmpty() || subtotal - discount >= 7500) 0 else 499)
        }
    }
}
