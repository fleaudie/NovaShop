package com.fleaudie.novashop.feature.home
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
@Composable fun HomeRoute(openBag: () -> Unit, viewModel: HomeViewModel = viewModel()) {
 val state by viewModel.state.collectAsStateWithLifecycle()
 HomeScreen(state, viewModel::onAction, openBag)
}
