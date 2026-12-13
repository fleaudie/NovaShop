package com.fleaudie.novashop.feature.orders.components
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.fleaudie.novashop.domain.model.*
import com.fleaudie.novashop.feature.bag.components.*
import java.text.DateFormat
import java.util.Date
@Composable fun OrderSummary(order: OrderRecord) {
    Text(order.status.name.uppercase(), color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelLarge)
    Text(DateFormat.getDateInstance(DateFormat.LONG).format(Date(order.createdAt)), style = MaterialTheme.typography.titleLarge)
    Text(order.id, style = MaterialTheme.typography.bodySmall)
}
@Composable fun OrderCard(order: OrderRecord, open: () -> Unit) {
    ElevatedCard(onClick = open, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            OrderSummary(order)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { order.items.take(3).forEach { AsyncImage(it.thumbnail, it.title, Modifier.size(64.dp).clip(RoundedCornerShape(12.dp))) } }
            HorizontalDivider()
            TotalLine("${order.items.sumOf { it.quantity }} items", money(order.total))
            Text("View order", color = MaterialTheme.colorScheme.primary)
        }
    }
}
@Composable fun OrderTimeline(status: OrderStatus) {
    Surface(shape = MaterialTheme.shapes.large, color = MaterialTheme.colorScheme.surfaceVariant, modifier = Modifier.fillMaxWidth().padding(top = 12.dp)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("ORDER TIMELINE · DEMO", style = MaterialTheme.typography.labelMedium)
            Text("●  Order confirmed")
            Text(if (status == OrderStatus.Cancelled) "●  Order cancelled" else "○  Dispatch — not simulated")
            if (status != OrderStatus.Cancelled) Text("○  Delivery — not simulated")
        }
    }
}
@Composable fun OrderLineRow(line: OrderLine) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        AsyncImage(line.thumbnail, line.title, Modifier.size(80.dp).clip(RoundedCornerShape(12.dp)))
        Column(Modifier.weight(1f)) { Text(line.title, style = MaterialTheme.typography.titleMedium); Text("${line.quantity} × ${money(line.unitCents)}"); Text("Discount: ${money(line.discount)}"); Text(money(line.unitCents * line.quantity - line.discount)) }
    }
}
@Composable fun OrderBreakdown(order: OrderRecord) {
    ElevatedCard(Modifier.fillMaxWidth()) { Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        TotalLine("Subtotal", money(order.subtotal)); TotalLine("Product savings", "−${money(order.discount)}"); TotalLine("Promo ${order.promo}", "−${money(order.promoDiscount)}"); TotalLine("Shipping", money(order.shipping)); HorizontalDivider(); TotalLine("Total", money(order.total))
    } }
}
