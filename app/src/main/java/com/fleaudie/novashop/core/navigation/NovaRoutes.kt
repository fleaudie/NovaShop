package com.fleaudie.novashop.core.navigation
import kotlinx.serialization.Serializable
@Serializable data object Splash
@Serializable data object Intro
@Serializable data object Home
@Serializable data object Explore
@Serializable data object Saved
@Serializable data object Profile
@Serializable data object Bag
@Serializable data object Checkout

@Serializable data class ProductDetails(val id: Int)
@Serializable data object Search
@Serializable data class Catalog(val category: String = "")
