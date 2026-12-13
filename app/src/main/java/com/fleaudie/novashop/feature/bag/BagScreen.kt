package com.fleaudie.novashop.feature.bag
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fleaudie.novashop.feature.bag.components.*
@Composable fun BagScreen(state: BagUiState, action: (BagAction) -> Unit, back: () -> Unit, openProduct: (Int) -> Unit, checkout: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) { IconButton(back) { Icon(Icons.Outlined.ArrowBack, "Back") }; Text("THE SHOPPING EDIT", letterSpacing = 2.sp, style = MaterialTheme.typography.labelMedium) }
        Text("Your bag", style = MaterialTheme.typography.headlineLarge)
        Text("${state.count} pieces selected", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(12.dp))
        state.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        when {
            state.loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
            state.readError -> Button(onClick = { action(BagAction.Retry) }) { Text("Retry") }
            state.items.isEmpty() -> Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Outlined.ShoppingBag, null, Modifier.size(64.dp), tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.height(16.dp)); Text("Room for something lovely", style = MaterialTheme.typography.titleLarge)
                Text("Your bag is waiting for your next discovery.")
                Button(onClick = back) { Text("Continue shopping") }
            }
            else -> LazyColumn(contentPadding = PaddingValues(vertical = 20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                items(state.items, key = { it.id }, contentType = { "bagItem" }) { item -> BagRow(item, !state.busy, { action(BagAction.Change(item.id, it)) }, { action(BagAction.Remove(item.id)) }, { openProduct(item.id) }) }
                item { Surface(shape = RoundedCornerShape(24.dp), color = MaterialTheme.colorScheme.secondaryContainer) {
                    Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("Order summary", style = MaterialTheme.typography.titleLarge)
                        TotalLine("Subtotal", money(state.totals.subtotal)); TotalLine("Discount", "−" + money(state.totals.discount)); TotalLine("Estimated shipping", if (state.totals.shipping == 0L) "Free" else money(state.totals.shipping))
                        HorizontalDivider(); Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) { Text("Estimated total", style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f)); Text(money(state.totals.total), style = MaterialTheme.typography.headlineSmall) }
                        Text("Free standard delivery on orders of $75 or more after discounts.", style = MaterialTheme.typography.bodySmall)
                        Button(onClick = checkout, enabled = !state.busy && state.items.all { it.quantity in 1..it.stock }, modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp)) { Text("Continue to checkout") }
                    }
                } }
            }
        }
    }
}
