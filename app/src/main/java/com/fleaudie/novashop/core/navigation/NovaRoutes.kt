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
@Serializable data object Orders
@Serializable data class OrderDetails(val id: String)

@Serializable data class ProductDetails(val id: Int)
@Serializable data object Search
@Serializable data class Catalog(val category: String = "")

@Serializable data object EditProfile
@Serializable data object Addresses

@Serializable data object Settings
@Serializable data object About
@Serializable data object Privacy
