package com.fleaudie.novashop.feature.discovery
sealed interface DiscoveryAction {
    data class Query(val value: String): DiscoveryAction
    data class Category(val value: String): DiscoveryAction
    data class Sort(val value: ProductSort): DiscoveryAction
    data class Favorite(val id: Int): DiscoveryAction
    data object More: DiscoveryAction
    data object Refresh: DiscoveryAction
}
