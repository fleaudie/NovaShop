package com.fleaudie.novashop.feature.discovery.components
import androidx.compose.foundation.*
import androidx.compose.animation.animateColorAsState
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.fleaudie.novashop.domain.model.Product
import com.fleaudie.novashop.feature.discovery.*

@Composable fun DiscoveryProductCard(product: Product, saved: Boolean, open: () -> Unit = {}, toggle: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    val favoriteTint by animateColorAsState(if (saved) colors.primary else colors.onSurface, label = "Favorite tint")
    Column(Modifier.clickable(onClickLabel = "View ${product.title}", onClick = open), verticalArrangement = Arrangement.spacedBy(5.dp)) {
        Box(Modifier.fillMaxWidth().aspectRatio(0.95f).clip(RoundedCornerShape(20.dp)).background(colors.secondaryContainer)) {
            AsyncImage(product.thumbnail, product.title, Modifier.fillMaxSize().padding(12.dp), contentScale = ContentScale.Fit, error = androidx.compose.ui.res.painterResource(android.R.drawable.ic_menu_gallery))
            if (product.discountPercentage >= 10) Surface(Modifier.align(Alignment.TopStart).padding(8.dp), shape = RoundedCornerShape(8.dp), color = colors.primaryContainer) { Text("-${product.discountPercentage.toInt()}%", Modifier.padding(horizontal = 7.dp, vertical = 4.dp), style = MaterialTheme.typography.labelSmall, color = colors.onPrimaryContainer) }
            Surface(Modifier.align(Alignment.TopEnd).padding(4.dp), shape = RoundedCornerShape(50), color = colors.surface.copy(alpha = 0.92f)) { IconButton(toggle) { Icon(if(saved) Icons.Outlined.Favorite else Icons.Outlined.FavoriteBorder, if(saved) "Remove favorite" else "Save favorite", tint = favoriteTint) } }
        }
        Text(product.category.categoryLabel().uppercase(), fontSize = 10.sp, letterSpacing = 1.sp, color = colors.onSurfaceVariant)
        Text(product.title, maxLines = 2, minLines = 2, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(java.lang.String.format(java.util.Locale.US, "$%.2f", product.price), fontWeight = FontWeight.Bold)
            Text("★ %.1f".format(java.util.Locale.US, product.rating), color = colors.primary, fontSize = 12.sp)
        }
    }
}
@Composable fun DiscoveryStatus(state: DiscoveryUiState, action: (DiscoveryAction) -> Unit) {
    if(state.loading) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            LinearProgressIndicator(Modifier.fillMaxWidth())
            Text(if (state.all.isEmpty()) "Curating your collection…" else "Refreshing the collection…", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
    if(state.error) {
        Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(16.dp)) {
            Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(if(state.all.isEmpty()) "Could not load products." else "Showing saved catalog. Connection unavailable.", Modifier.weight(1f))
                TextButton({ action(DiscoveryAction.Refresh) }) { Text("Retry") }
            }
        }
    }
    if(!state.loading && !state.error && state.matches.isEmpty()) Column(Modifier.fillMaxWidth().padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(Icons.Outlined.Search, null, Modifier.size(40.dp))
        Text("Nothing found", style = MaterialTheme.typography.titleLarge)
        Text("Try a different search or category.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        TextButton({ action(DiscoveryAction.Query("")); action(DiscoveryAction.Category("")) }) { Text("Clear filters") }
    }
}
@Composable fun CategoryChips(state: DiscoveryUiState, action: (DiscoveryAction) -> Unit) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(listOf("") + state.categories) { category -> FilterChip(state.category == category, { action(DiscoveryAction.Category(category)) }, { Text(if(category.isEmpty()) "All" else category.categoryLabel()) }) }
    }
}
