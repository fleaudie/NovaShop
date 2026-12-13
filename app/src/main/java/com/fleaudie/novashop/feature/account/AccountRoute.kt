package com.fleaudie.novashop.feature.account
import androidx.compose.runtime.*
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.hilt.navigation.compose.hiltViewModel
@Composable fun AccountRoute(mode: String, back: () -> Unit, orders: () -> Unit = {}, edit: () -> Unit = {}, addresses: () -> Unit = {}, settings: () -> Unit = {}, model: AccountViewModel = hiltViewModel()) {
    val state by model.state.collectAsStateWithLifecycle()
    AccountScreen(mode, state, model::action, back, orders, edit, addresses, settings)
}
