package com.fleaudie.novashop.feature.checkout.components
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.fleaudie.novashop.domain.model.CheckoutTotals
import com.fleaudie.novashop.feature.bag.components.*
@Composable fun CheckoutSection(title: String, content: @Composable ColumnScope.() -> Unit) {
    Surface(shape = RoundedCornerShape(24.dp), color = MaterialTheme.colorScheme.surfaceVariant) {
        Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(title, style = MaterialTheme.typography.titleLarge); content()
        }
    }
}
@Composable fun CheckoutChoice(title: String, detail: String, selected: Boolean, select: () -> Unit) {
    Surface(shape = RoundedCornerShape(16.dp), color = if (selected) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surface) {
        Row(Modifier.fillMaxWidth().clickable(onClick = select).padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            RadioButton(selected = selected, onClick = null)
            Column(Modifier.padding(start = 12.dp)) { Text(title, style = MaterialTheme.typography.titleMedium); Text(detail, style = MaterialTheme.typography.bodySmall) }
        }
    }
}
@Composable fun CheckoutSummary(totals: CheckoutTotals) {
    CheckoutSection("Order summary") {
        TotalLine("Subtotal", money(totals.subtotal)); TotalLine("Product discounts", "−" + money(totals.productDiscount))
        if (totals.promoDiscount > 0) TotalLine("Promotion", "−" + money(totals.promoDiscount))
        TotalLine("Delivery", if (totals.shipping == 0L) "Free" else money(totals.shipping))
        HorizontalDivider(); TotalLine("Total · USD", money(totals.total))
    }
}
