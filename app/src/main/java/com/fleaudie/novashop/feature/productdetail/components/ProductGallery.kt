package com.fleaudie.novashop.feature.productdetail.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import kotlinx.coroutines.launch

@Composable
fun ProductGallery(images: List<String>, title: String) {
    val photos = images.filter { it.isNotBlank() }.distinct()
    val colors = MaterialTheme.colorScheme
    if (photos.isEmpty()) {
        Surface(shape = RoundedCornerShape(28.dp), color = colors.secondaryContainer) {
            Box(Modifier.fillMaxWidth().aspectRatio(1.05f), contentAlignment = Alignment.Center) {
                Text("Image unavailable", color = colors.onSecondaryContainer)
            }
        }
        return
    }
    val pager = rememberPagerState { photos.size }
    val scope = rememberCoroutineScope()
    var expanded by rememberSaveable { mutableStateOf(false) }
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        HorizontalPager(pager, Modifier.fillMaxWidth().aspectRatio(1.05f).clip(RoundedCornerShape(28.dp)).background(colors.secondaryContainer)) { page ->
            GalleryPhoto(photos[page], "$title image ${page + 1}", Modifier.fillMaxSize().clickable(onClickLabel = "Open image gallery") { expanded = true }.padding(24.dp))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
            photos.forEachIndexed { index, _ ->
                val color by animateColorAsState(if (pager.currentPage == index) colors.primary else colors.outlineVariant, label = "Gallery indicator")
                Box(Modifier.size(if (pager.currentPage == index) 20.dp else 7.dp, 7.dp).clip(RoundedCornerShape(50)).background(color))
            }
        }
        Text("${pager.currentPage + 1} / ${photos.size} · Tap to enlarge", style = MaterialTheme.typography.labelMedium, color = colors.onSurfaceVariant)
    }
    if (expanded) Dialog(onDismissRequest = { expanded = false }, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        val fullPager = rememberPagerState(initialPage = pager.currentPage.coerceIn(0, photos.lastIndex)) { photos.size }
        Surface(Modifier.fillMaxSize(), color = colors.surface) {
            Column(Modifier.fillMaxSize().systemBarsPadding().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(title, Modifier.weight(1f), style = MaterialTheme.typography.titleMedium, maxLines = 2)
                    TextButton(onClick = { expanded = false }) { Text("Close") }
                }
                HorizontalPager(fullPager, Modifier.weight(1f).fillMaxWidth()) { page ->
                    GalleryPhoto(photos[page], "$title image ${page + 1}", Modifier.fillMaxSize())
                }
                Text("${fullPager.currentPage + 1} / ${photos.size}", Modifier.padding(16.dp), style = MaterialTheme.typography.labelLarge)
                LaunchedEffect(fullPager.currentPage) { scope.launch { pager.scrollToPage(fullPager.currentPage.coerceIn(0, photos.lastIndex)) } }
            }
        }
    }
}

@Composable
private fun GalleryPhoto(url: String, description: String, modifier: Modifier) {
    AsyncImage(url, description, modifier, contentScale = ContentScale.Fit,
        placeholder = androidx.compose.ui.res.painterResource(android.R.drawable.ic_menu_gallery),
        error = androidx.compose.ui.res.painterResource(android.R.drawable.ic_menu_gallery))
}
