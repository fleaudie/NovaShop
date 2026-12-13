package com.fleaudie.novashop.feature.productdetail
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import com.fleaudie.novashop.feature.discovery.components.DiscoveryProductCard
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import com.fleaudie.novashop.core.designsystem.components.rememberChangePulse
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fleaudie.novashop.feature.productdetail.components.ProductGallery
import java.util.Locale

@Composable fun ProductDetailScreen(state: ProductDetailUiState, action: (ProductDetailAction) -> Unit, back: () -> Unit, openProduct: (Int) -> Unit = {}, openBag: () -> Unit = {}, bagCount: Int = 0) {
    val colors = MaterialTheme.colorScheme
    val detail = state.detail
    val haptic = LocalHapticFeedback.current
    LaunchedEffect(state.bagMessage) {
        if (state.bagMessage == "Added to your bag.") haptic.performHapticFeedback(HapticFeedbackType.LongPress)
    }
    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        Row(Modifier.fillMaxWidth().padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(back) { Icon(Icons.Outlined.ArrowBack, "Back") }
            Text("THE PRODUCT EDIT", modifier = Modifier.weight(1f), style = MaterialTheme.typography.labelMedium, letterSpacing = 2.sp)
            com.fleaudie.novashop.feature.bag.components.BagIcon(bagCount, openBag)
            if (detail != null) IconButton({ action(ProductDetailAction.Toggle(detail.product)) }) { Icon(if (detail.product.id in state.saved) Icons.Outlined.Favorite else Icons.Outlined.FavoriteBorder, if (detail.product.id in state.saved) "Remove favorite" else "Save favorite", modifier = rememberChangePulse(detail.product.id in state.saved), tint = colors.primary) }
        }
        if (state.engagementError) Text("Could not update saved items. Try again.", color = colors.error)
        if (state.loading && detail == null) {
            Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    CircularProgressIndicator()
                    Text("Discovering the details…", color = colors.onSurfaceVariant)
                }
            }
        } else if (state.loading) LinearProgressIndicator(Modifier.fillMaxWidth())
        if (state.error && detail != null) Surface(color = colors.secondaryContainer, shape = RoundedCornerShape(16.dp)) {
            Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(if (detail == null) "Could not load product." else "Showing saved details. Connection unavailable.", Modifier.weight(1f))
                TextButton({ action(ProductDetailAction.Retry) }) { Text("Retry") }
            }
        }
        if (state.error && detail == null) {
            Box(Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                Column(Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Details are unavailable", style = MaterialTheme.typography.headlineSmall, textAlign = TextAlign.Center)
                    Text("Check your connection and try again.", color = colors.onSurfaceVariant, textAlign = TextAlign.Center)
                    Button({ action(ProductDetailAction.Retry) }) { Text("Retry") }
                }
            }
        }
        if (detail != null) LazyColumn(modifier = Modifier.weight(1f), contentPadding = PaddingValues(top = 12.dp, bottom = 32.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
            item { ProductGallery(detail.images.ifEmpty { listOf(detail.product.thumbnail) }, detail.product.title) }
            item { Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text((detail.brand ?: detail.product.category.replace('-', ' ')).uppercase(Locale.US), color = colors.primary, letterSpacing = 2.sp, style = MaterialTheme.typography.labelMedium)
                Text(detail.product.title, style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(String.format(Locale.US, "$%.2f", detail.product.price), style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                    if (detail.product.discountPercentage > 0) Surface(color = colors.primaryContainer, shape = RoundedCornerShape(8.dp)) { Text(String.format(Locale.US, "%.0f%% off", detail.product.discountPercentage), Modifier.padding(8.dp), color = colors.onPrimaryContainer) }
                }
                Text(String.format(Locale.US, "★ %.1f  ·  %d reviews", detail.product.rating, detail.reviews.size), color = colors.primary)
                Text(if (detail.stock > 0) "In stock · ${detail.stock} available" else "Out of stock", color = if (detail.stock > 0) colors.tertiary else colors.error)
            } }
            item { HorizontalDivider(); Spacer(Modifier.height(12.dp)); Text("The details", style = MaterialTheme.typography.titleLarge); Spacer(Modifier.height(8.dp)); Text(detail.description, style = MaterialTheme.typography.bodyLarge) }
            item { Surface(color = colors.secondaryContainer, shape = RoundedCornerShape(20.dp)) { Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Good to know", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                listOf("Delivery" to detail.shipping, "Returns" to detail.returns, "Warranty" to detail.warranty).forEach { (label, value) -> if (value.isNotBlank()) { Text(label, fontWeight = FontWeight.SemiBold); Text(value, style = MaterialTheme.typography.bodyMedium) } }
            } } }
            item { Text("Customer reviews", style = MaterialTheme.typography.titleLarge); if (detail.reviews.isEmpty()) Text("No reviews yet.") else Text("${detail.reviews.size} customer reviews", color = colors.onSurfaceVariant) }
            items(detail.reviews) { review -> Surface(shape = RoundedCornerShape(16.dp), color = colors.surfaceVariant) { Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) { Text(review.name, fontWeight = FontWeight.SemiBold); Text("★ ${review.rating}/5", color = colors.primary); Text(review.comment) } } }
            if (state.related.isNotEmpty()) item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("You may also love", style = MaterialTheme.typography.titleLarge)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) { items(state.related, key = { it.id }) { product ->
                        Box(Modifier.width(150.dp)) { DiscoveryProductCard(product, product.id in state.saved, { openProduct(product.id) }) { action(ProductDetailAction.Toggle(product)) } }
                    } }
                }
            }
        }
        if (detail != null) {
            state.bagMessage?.let { Text(it, style = MaterialTheme.typography.bodySmall) }
            Button(onClick = { action(ProductDetailAction.AddToBag) }, enabled = detail.stock > 0 && !state.bagBusy, modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).heightIn(min = 56.dp)) { Text(if (state.bagBusy) "Adding…" else if (detail.stock <= 0) "Out of stock" else "Add to bag") }
        }
    }
}
