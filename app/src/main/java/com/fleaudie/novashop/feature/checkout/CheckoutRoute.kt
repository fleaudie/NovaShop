package com.fleaudie.novashop.feature.checkout
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.*
import androidx.lifecycle.compose.collectAsStateWithLifecycle
@Composable fun CheckoutRoute(back: () -> Unit, model: CheckoutViewModel, continueShopping: () -> Unit, openOrder: (String) -> Unit) {
    LaunchedEffect(model) { model.prepare() }
    val state by model.state.collectAsStateWithLifecycle()
    val finish = { model.onAction(CheckoutAction.DismissReceipt); continueShopping() }
    BackHandler(enabled = state.review || state.submitting || state.receipt != null) {
        if (state.receipt != null) finish() else if (!state.submitting) model.onAction(CheckoutAction.Edit)
    }
    val receipt = state.receipt
    if (receipt != null) OrderConfirmationScreen(receipt, finish) { model.onAction(CheckoutAction.DismissReceipt); openOrder(receipt.id) }
    else CheckoutScreen(state, model::onAction) { if (!state.submitting) { if (state.review) model.onAction(CheckoutAction.Edit) else back() } }
}
