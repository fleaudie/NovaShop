package com.fleaudie.novashop.feature.saved
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fleaudie.novashop.feature.discovery.components.DiscoveryProductCard
@Composable fun SavedScreen(state: SavedUiState, action: (SavedAction) -> Unit, openProduct: (Int) -> Unit, explore: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    LazyVerticalGrid(GridCells.Adaptive(150.dp), contentPadding = PaddingValues(20.dp), horizontalArrangement = Arrangement.spacedBy(14.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
        item(span = { GridItemSpan(maxLineSpan) }) { Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("YOUR PERSONAL EDIT", letterSpacing = 2.sp, style = MaterialTheme.typography.labelSmall, color = colors.primary)
            Text("Saved for later", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold)
            Text("A little collection of things you love.", color = colors.onSurfaceVariant)
            if (!state.loading) Text(if (state.products.size == 1) "1 saved item" else "${state.products.size} saved items", style = MaterialTheme.typography.labelLarge)
        } }
        if (state.loading) item(span = { GridItemSpan(maxLineSpan) }) { LinearProgressIndicator(Modifier.fillMaxWidth()) }
        if (state.error) item(span = { GridItemSpan(maxLineSpan) }) { Surface(shape = RoundedCornerShape(16.dp), color = colors.errorContainer) { Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) { Text("Could not update saved items.", Modifier.weight(1f), color = colors.onErrorContainer); TextButton({ action(SavedAction.Retry) }) { Text("Retry") } } } }
        if (!state.loading && !state.error && state.products.isEmpty()) item(span = { GridItemSpan(maxLineSpan) }) {
            Surface(shape = RoundedCornerShape(28.dp), color = colors.secondaryContainer) { Column(Modifier.fillMaxWidth().padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Icon(Icons.Outlined.FavoriteBorder, null, Modifier.size(48.dp), tint = colors.primary)
                Text("Make it yours", style = MaterialTheme.typography.headlineSmall, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                Text("Save your favorite finds and come back whenever you like.", textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                Button(explore) { Text("Explore the collection") }
            } }
        }
        items(state.products, key = { it.id }, contentType = { "product" }) { product -> DiscoveryProductCard(product, true, { openProduct(product.id) }) { action(SavedAction.Toggle(product)) } }
    }
}
