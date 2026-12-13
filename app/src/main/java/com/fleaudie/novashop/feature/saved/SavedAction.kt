package com.fleaudie.novashop.feature.saved
import com.fleaudie.novashop.domain.model.Product
sealed interface SavedAction { data object Retry : SavedAction; data class Toggle(val product: Product): SavedAction }
