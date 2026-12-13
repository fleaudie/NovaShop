package com.fleaudie.novashop.feature.saved
import androidx.compose.runtime.*
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
@Composable fun SavedRoute(openProduct: (Int) -> Unit, explore: () -> Unit, model: SavedViewModel = hiltViewModel()) {
    val state by model.state.collectAsStateWithLifecycle()
    SavedScreen(state, model::onAction, openProduct, explore)
}
