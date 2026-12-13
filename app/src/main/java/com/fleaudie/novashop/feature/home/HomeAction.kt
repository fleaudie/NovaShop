package com.fleaudie.novashop.feature.home

sealed interface HomeAction {
 data class Search(val query: String): HomeAction
 data class Category(val name: String): HomeAction
 data class ToggleFavorite(val name: String): HomeAction
 data object Reset: HomeAction
}
