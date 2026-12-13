package com.fleaudie.novashop.feature.checkout
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.ui.draw.scale
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fleaudie.novashop.domain.model.OrderReceipt
import com.fleaudie.novashop.feature.bag.components.money
@Composable fun OrderConfirmationScreen(receipt: OrderReceipt, continueShopping: () -> Unit, openOrder: () -> Unit) {
    val reveal = remember(receipt.id) { Animatable(0.85f) }
    LaunchedEffect(receipt.id) { reveal.animateTo(1f, tween(240)) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(20.dp)) {
        Spacer(Modifier.height(28.dp))
        Text("NOVA / THE FINAL EDIT", letterSpacing = 3.sp, style = MaterialTheme.typography.labelMedium)
        Surface(shape = MaterialTheme.shapes.extraLarge, color = MaterialTheme.colorScheme.primaryContainer) {
            Icon(Icons.Outlined.CheckCircle, null, Modifier.padding(24.dp).size(64.dp).scale(reveal.value), tint = MaterialTheme.colorScheme.onPrimaryContainer)
        }
        Text("It's yours.", style = MaterialTheme.typography.displaySmall)
        Text("Your demo order has been placed. Thank you for shopping with Nova.", textAlign = TextAlign.Center, style = MaterialTheme.typography.bodyLarge)
        OutlinedCard(Modifier.fillMaxWidth(), shape = MaterialTheme.shapes.extraLarge) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("ORDER CONFIRMED", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                Text(receipt.id, style = MaterialTheme.typography.bodySmall)
                HorizontalDivider()
                Text("${receipt.count} items · ${receipt.delivery.name} delivery")
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Text("Total"); Text(money(receipt.total), style = MaterialTheme.typography.titleLarge) }
                Text("Simulation only. No payment was collected.", style = MaterialTheme.typography.bodySmall)
            }
        }
        OutlinedButton(onClick = openOrder, modifier = Modifier.fillMaxWidth()) { Text("View order details") }
        Button(onClick = continueShopping, modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp)) { Text("Continue shopping") }
    }
}
