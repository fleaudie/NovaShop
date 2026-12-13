package com.fleaudie.novashop.feature.bag.components
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.font.FontWeight
import coil.compose.AsyncImage
import com.fleaudie.novashop.domain.model.BagItem
import java.util.Locale
fun money(cents: Long) = String.format(Locale.US, "$%.2f", cents / 100.0)
@Composable fun BagRow(item: BagItem, enabled: Boolean, change: (Int) -> Unit, remove: () -> Unit, open: () -> Unit) {
    Surface(shape = RoundedCornerShape(22.dp), color = MaterialTheme.colorScheme.surfaceVariant) {
        Row(Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            AsyncImage(item.thumbnail, item.title, Modifier.size(72.dp).clip(RoundedCornerShape(16.dp)).clickable(onClick = open))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(item.title, Modifier.clickable(onClick = open), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text(money(item.subtotal - item.discount), color = MaterialTheme.colorScheme.primary)
                Text("${item.stock} available · last known stock", style = MaterialTheme.typography.labelSmall)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    OutlinedButton(onClick = { change(-1) }, enabled = enabled && item.quantity > 1, contentPadding = PaddingValues(0.dp), modifier = Modifier.sizeIn(minWidth = 48.dp, minHeight = 48.dp).semantics { contentDescription = "Decrease quantity of ${item.title}" }) { Text("−") }
                    Text(item.quantity.toString(), Modifier.padding(horizontal = 4.dp))
                    OutlinedButton(onClick = { change(1) }, enabled = enabled && item.quantity < item.stock, contentPadding = PaddingValues(0.dp), modifier = Modifier.sizeIn(minWidth = 48.dp, minHeight = 48.dp).semantics { contentDescription = "Increase quantity of ${item.title}" }) { Text("+") }
                }
                TextButton(onClick = remove, enabled = enabled) { Text("Remove") }
            }
        }
    }
}
@Composable fun TotalLine(label: String, value: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Text(label, Modifier.weight(1f).padding(end = 8.dp)); Text(value, fontWeight = FontWeight.Medium) }
}
