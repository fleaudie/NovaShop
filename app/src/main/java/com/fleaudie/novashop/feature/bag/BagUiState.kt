package com.fleaudie.novashop.feature.bag
import com.fleaudie.novashop.domain.model.*
data class BagUiState(val items: List<BagItem> = emptyList(), val loading: Boolean = true, val error: String? = null, val readError: Boolean = false, val busy: Boolean = false) {
    val count get() = items.sumOf { it.quantity }
    val totals get() = BagTotals.from(items)
}
