package com.fleaudie.novashop.feature.orders
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.fleaudie.novashop.domain.model.*
import com.fleaudie.novashop.feature.orders.components.*
@OptIn(ExperimentalMaterial3Api::class)
@Composable fun OrdersScreen(state: OrdersUiState, id: String?, back: () -> Unit, open: (String) -> Unit, bag: () -> Unit, action: (OrdersAction) -> Unit) {
    var confirm by remember { mutableStateOf(false) }
    val order = state.orders.firstOrNull { it.id == id }
    Scaffold(topBar = { TopAppBar(title = { Text(if (id == null) "My orders" else "Order details") }, navigationIcon = { TextButton(onClick = back) { Text("Back") } }) }) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item { Text("NOVA / YOUR PURCHASES", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary) }
            if (state.loading) item { CircularProgressIndicator() }
            else if (state.error != null) item { Text(state.error); Button(onClick = { action(OrdersAction.Retry) }) { Text("Retry") } }
            else if (id == null) {
                item { Text("Your collection.", style = MaterialTheme.typography.headlineLarge); Text("Saved on this device · Demo orders") }
                item { Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { listOf(null, OrderStatus.Confirmed, OrderStatus.Cancelled).forEach { status -> FilterChip(selected = state.filter == status, onClick = { action(OrdersAction.Filter(status)) }, label = { Text(status?.name ?: "All") }) } } }
                val filtered = state.orders.filter { state.filter == null || it.status == state.filter }
                if (filtered.isEmpty()) item { Text("No orders here yet.", style = MaterialTheme.typography.titleLarge); Text("Your purchases will appear here.") }
                items(filtered, key = { it.id }, contentType = { "order" }) { OrderCard(it) { open(it.id) } }
            } else if (order == null) item { Text("Order not found.") }
            else {
                item { Column(verticalArrangement = Arrangement.spacedBy(16.dp)) { OrderSummary(order); OrderTimeline(order.status) } }
                item { Text("THE ITEMS", style = MaterialTheme.typography.labelLarge) }
                items(order.items, key = { it.productId }, contentType = { "orderLine" }) { OrderLineRow(it) }
                item { OrderBreakdown(order) }
                item { Text("DELIVERY & PAYMENT", style = MaterialTheme.typography.labelLarge); Text(order.address.name); Text(order.address.email); Text(order.address.street); Text("${order.address.city}, ${order.address.postalCode}, ${order.address.country}"); Text("${order.delivery} delivery · ${if (order.payment == "DemoCard") "Demo card" else "Pay on delivery"}"); Text("Simulation only. No payment collected.") }
                item { Button(onClick = { action(OrdersAction.Reorder(order)) }, enabled = !state.busy, modifier = Modifier.fillMaxWidth()) { Text("Buy again") }; if (order.status == OrderStatus.Confirmed) OutlinedButton(onClick = { confirm = true }, enabled = !state.busy, modifier = Modifier.fillMaxWidth()) { Text("Cancel demo order") }; if (state.busy) LinearProgressIndicator(Modifier.fillMaxWidth()) }
            }
        }
    }
    if (confirm && order != null) AlertDialog(onDismissRequest = { confirm = false }, title = { Text("Cancel this order?") }, text = { Text("This demo order will remain in your history as cancelled.") }, confirmButton = { TextButton(onClick = { confirm = false; action(OrdersAction.Cancel(order.id)) }) { Text("Cancel order") } }, dismissButton = { TextButton(onClick = { confirm = false }) { Text("Keep order") } })
    state.message?.let { message -> AlertDialog(onDismissRequest = { action(OrdersAction.ClearMessage) }, title = { Text("Order update") }, text = { Text(message) }, confirmButton = { TextButton(onClick = { action(OrdersAction.ClearMessage); if (state.reordered) bag() }) { Text(if (state.reordered) "View bag" else "OK") } }) }
}
