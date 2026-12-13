package com.fleaudie.novashop.feature.productdetail.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import coil.request.ImageRequest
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
                var scale by remember(fullPager.currentPage) { mutableFloatStateOf(1f) }
                var offset by remember(fullPager.currentPage) { mutableStateOf(Offset.Zero) }
                HorizontalPager(fullPager, Modifier.weight(1f).fillMaxWidth(), userScrollEnabled = scale <= 1f) { page ->
                    if (page == fullPager.currentPage) {
                        BoxWithConstraints(Modifier.fillMaxSize().clip(RoundedCornerShape(12.dp))) {
                            val width = constraints.maxWidth.toFloat()
                            val height = constraints.maxHeight.toFloat()
                            fun clamp(value: Offset, zoom: Float): Offset {
                                val x = width * (zoom - 1f) / 2f
                                val y = height * (zoom - 1f) / 2f
                                return Offset(value.x.coerceIn(-x, x), value.y.coerceIn(-y, y))
                            }
                            val transform = rememberTransformableState { zoom, pan, _ ->
                                val next = (scale * zoom).coerceIn(1f, 4f)
                                offset = clamp(offset + pan, next)
                                scale = next
                            }
                            Box(Modifier.fillMaxSize()
                                .pointerInput(page) { detectTapGestures(onDoubleTap = {
                                    scale = if (scale > 1f) 1f else 2.5f
                                    offset = Offset.Zero
                                }) }
                                .transformable(transform, canPan = { scale > 1f })) {
                                GalleryPhoto(photos[page], "$title image ${page + 1}", Modifier.fillMaxSize().graphicsLayer {
                                    scaleX = scale; scaleY = scale
                                    translationX = offset.x; translationY = offset.y
                                })
                            }
                        }
                    } else GalleryPhoto(photos[page], "$title image ${page + 1}", Modifier.fillMaxSize())
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Pinch or double-tap to zoom", Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
                    TextButton(onClick = { scale = 1f; offset = Offset.Zero }, enabled = scale > 1f) { Text("Reset zoom") }
                }
                Text("${fullPager.currentPage + 1} / ${photos.size}", Modifier.padding(16.dp), style = MaterialTheme.typography.labelLarge)
                LaunchedEffect(fullPager.currentPage) { scope.launch { pager.scrollToPage(fullPager.currentPage.coerceIn(0, photos.lastIndex)) } }
            }
        }
    }
}

@Composable
private fun GalleryPhoto(url: String, description: String, modifier: Modifier) {
    AsyncImage(ImageRequest.Builder(LocalContext.current).data(url).crossfade(true).build(), description, modifier, contentScale = ContentScale.Fit,
        placeholder = androidx.compose.ui.res.painterResource(android.R.drawable.ic_menu_gallery),
        error = androidx.compose.ui.res.painterResource(android.R.drawable.ic_menu_gallery))
}
