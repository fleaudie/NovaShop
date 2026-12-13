package com.fleaudie.novashop.feature.orders
import androidx.compose.runtime.*
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
@Composable fun OrdersRoute(id: String? = null, back: () -> Unit, open: (String) -> Unit, bag: () -> Unit, model: OrdersViewModel = hiltViewModel()) {
    val state by model.state.collectAsStateWithLifecycle()
    OrdersScreen(state, id, back, open, bag, model::onAction)
}
