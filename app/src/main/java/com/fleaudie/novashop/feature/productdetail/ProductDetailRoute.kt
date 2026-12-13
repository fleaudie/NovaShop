package com.fleaudie.novashop.feature.productdetail
import androidx.compose.runtime.*
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.hilt.navigation.compose.hiltViewModel
@Composable fun ProductDetailRoute(back: () -> Unit, openProduct: (Int) -> Unit = {}, openBag: () -> Unit = {}, bagCount: Int = 0, model: ProductDetailViewModel = hiltViewModel()) {
    val state by model.state.collectAsStateWithLifecycle()
    ProductDetailScreen(state, model::onAction, back, openProduct, openBag, bagCount)
}
