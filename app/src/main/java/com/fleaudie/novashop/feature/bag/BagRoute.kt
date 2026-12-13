package com.fleaudie.novashop.feature.bag
import androidx.compose.runtime.*
import androidx.lifecycle.compose.collectAsStateWithLifecycle
@Composable fun BagRoute(model: BagViewModel, back: () -> Unit, openProduct: (Int) -> Unit, checkout: () -> Unit) {
    val state by model.state.collectAsStateWithLifecycle()
    BagScreen(state, model::onAction, back, openProduct, checkout)
}
