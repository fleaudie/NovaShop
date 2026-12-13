package com.fleaudie.novashop.feature.discovery
import androidx.compose.foundation.*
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
import com.fleaudie.novashop.feature.discovery.components.*

@Composable fun DiscoveryScreen(state: DiscoveryUiState, action: (DiscoveryAction) -> Unit, mode: String, back: () -> Unit, openSearch: () -> Unit, openCatalog: (String) -> Unit, openBag: () -> Unit, openProduct: (Int) -> Unit, bagCount: Int = 0) {
    val colors = MaterialTheme.colorScheme
    var sortOpen by remember { mutableStateOf(false) }
    val grid = rememberLazyGridState()
    LaunchedEffect(state.query, state.category, state.sort) { grid.scrollToItem(0) }
    val nearEnd by remember(state.visible.size) { derivedStateOf { val last = grid.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: -1; last >= grid.layoutInfo.totalItemsCount - 4 && last >= 0 } }
    LaunchedEffect(nearEnd, state.limit, mode) { if(nearEnd && mode != "Explore" && state.visible.size < state.matches.size) action(DiscoveryAction.More) }
    LazyVerticalGrid(GridCells.Adaptive(150.dp), state = grid, contentPadding = PaddingValues(20.dp), horizontalArrangement = Arrangement.spacedBy(14.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                if(mode == "Search" || mode == "Catalog") IconButton(back) { Icon(Icons.Outlined.ArrowBack, "Back") }
                Column(Modifier.weight(1f)) {
                    Text(if(mode == "Home") "nova.shop" else if(mode == "Catalog" && state.category.isNotEmpty()) state.category.categoryLabel() else mode, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold)
                    Text(if(mode == "Home") "THE GOOD LIFE, CURATED" else "FIND YOUR EVERYDAY FAVORITES", style = MaterialTheme.typography.labelSmall, letterSpacing = 1.sp, color = colors.onSurfaceVariant)
                }
                if(mode == "Home") com.fleaudie.novashop.feature.bag.components.BagIcon(bagCount, openBag)
            }
        }
        item(span = { GridItemSpan(maxLineSpan) }) {
            if(mode == "Search") OutlinedTextField(state.query, { action(DiscoveryAction.Query(it)) }, Modifier.fillMaxWidth(), singleLine = true, label = { Text("Search products") }, leadingIcon = { Icon(Icons.Outlined.Search, null) }, trailingIcon = { if (state.query.isNotEmpty()) IconButton({ action(DiscoveryAction.Query("")) }) { Icon(Icons.Outlined.Close, "Clear") } }, shape = RoundedCornerShape(18.dp))
            else OutlinedButton(openSearch, Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp)) { Icon(Icons.Outlined.Search, null); Spacer(Modifier.width(8.dp)); Text("Find something you love") }
        }
        if(mode == "Home") item(span = { GridItemSpan(maxLineSpan) }) {
            Column(Modifier.fillMaxWidth().clip(MaterialTheme.shapes.extraLarge).background(colors.secondaryContainer).padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1.2f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("THE EVERYDAY EDIT", style = MaterialTheme.typography.labelSmall, letterSpacing = 1.sp, color = colors.primary)
                    Text("Little things.\nBetter living.", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Text("Thoughtfully curated essentials.", style = MaterialTheme.typography.bodySmall)

                }
                AsyncImage(state.all.firstOrNull { it.category == "fragrances" }?.thumbnail, "Featured product", Modifier.weight(1f).aspectRatio(0.8f), contentScale = ContentScale.Fit)
                }
                Button({ openCatalog("") }, Modifier.fillMaxWidth().heightIn(min = 52.dp)) { Text("Shop the edit") }
            }
        }
        item(span = { GridItemSpan(maxLineSpan) }) { DiscoveryStatus(state, action) }
        if (state.engagementError) item(span = { GridItemSpan(maxLineSpan) }) { Text("Could not update saved items. Try again.", color = colors.error) }
        if (mode == "Home" && state.recent.isNotEmpty()) item(span = { GridItemSpan(maxLineSpan) }) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Recently viewed", style = MaterialTheme.typography.titleLarge)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) { items(state.recent, key = { it.id }, contentType = { "product" }) { product ->
                    Box(Modifier.width(150.dp)) { DiscoveryProductCard(product, product.id in state.saved, { openProduct(product.id) }) { action(DiscoveryAction.Favorite(product.id)) } }
                } }
            }
        }
        if(mode == "Explore") {
            items(state.categories, key = { it }, contentType = { "category" }) { category ->
                Column(Modifier.clip(RoundedCornerShape(20.dp)).background(colors.secondaryContainer).clickable { openCatalog(category) }.padding(12.dp)) {
                    AsyncImage(state.all.firstOrNull { it.category == category }?.thumbnail, null, Modifier.fillMaxWidth().aspectRatio(1.2f), contentScale = ContentScale.Fit)
                    Text(category.categoryLabel(), fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                    Row(verticalAlignment = Alignment.CenterVertically) { Text("${state.all.count { it.category == category }} products", Modifier.weight(1f), style = MaterialTheme.typography.bodySmall); Icon(Icons.Outlined.ArrowForward, null, Modifier.size(18.dp)) }
                }
            }
        } else {
            item(span = { GridItemSpan(maxLineSpan) }) { CategoryChips(state, action) }
            item(span = { GridItemSpan(maxLineSpan) }) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) { Text(if(mode == "Home") "Discover the collection" else "Products", style = MaterialTheme.typography.titleLarge); Text("${state.matches.size} finds", style = MaterialTheme.typography.bodySmall, color = colors.onSurfaceVariant) }
                    Box { TextButton({ sortOpen = true }) { Text(if (state.sort == ProductSort.Recommended) "Sort" else state.sort.label, maxLines = 1); Icon(Icons.Outlined.KeyboardArrowDown, null) }; DropdownMenu(sortOpen, { sortOpen = false }) { ProductSort.entries.forEach { sort -> DropdownMenuItem({ Text(sort.label) }, { action(DiscoveryAction.Sort(sort)); sortOpen = false }) } } }
                }
            }
            items(state.visible, key = { it.id }, contentType = { "product" }) { product -> DiscoveryProductCard(product, product.id in state.saved, open = { openProduct(product.id) }) { action(DiscoveryAction.Favorite(product.id)) } }
            if(state.visible.size < state.matches.size) item(span = { GridItemSpan(maxLineSpan) }) { OutlinedButton({ action(DiscoveryAction.More) }, Modifier.fillMaxWidth()) { Text("Load more") } }
        }
    }
}
