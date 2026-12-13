package com.fleaudie.novashop.feature.bag
sealed interface BagAction {
    data class Change(val id: Int, val delta: Int): BagAction
    data class Remove(val id: Int): BagAction
    data object Retry: BagAction
}
