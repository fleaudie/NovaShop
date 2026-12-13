package com.fleaudie.novashop.feature.discovery
import androidx.compose.runtime.*
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.hilt.navigation.compose.hiltViewModel
@Composable fun DiscoveryRoute(mode: String, category: String = "", back: () -> Unit = {}, openSearch: () -> Unit, openCatalog: (String) -> Unit, openBag: () -> Unit = {}, openProduct: (Int) -> Unit = {}, bagCount: Int = 0, model: DiscoveryViewModel = hiltViewModel()) {
    val state by model.state.collectAsStateWithLifecycle()
    LaunchedEffect(category) { if(category.isNotEmpty()) model.onAction(DiscoveryAction.Category(category)) }
    DiscoveryScreen(state, model::onAction, mode, back, openSearch, openCatalog, openBag, openProduct, bagCount)
}
