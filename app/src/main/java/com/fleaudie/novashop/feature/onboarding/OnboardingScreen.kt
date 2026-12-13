package com.fleaudie.novashop.feature.onboarding

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable fun OnboardingScreen(finish: () -> Unit) {
    var page by rememberSaveable { mutableIntStateOf(0) }
    val colors = MaterialTheme.colorScheme
    val titles = listOf("Find your everyday favorites.", "Make it yours.", "Good things are in the bag.")
    val descriptions = listOf("Discover thoughtful essentials for a life well lived.", "Save the pieces you love and explore at your own pace.", "A simpler way to shop, from discovery to delivery.")
    val labels = listOf("DISCOVER", "COLLECT", "ENJOY")
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp), verticalArrangement = Arrangement.spacedBy(24.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("nova.shop", style = MaterialTheme.typography.headlineSmall)
            TextButton(onClick = finish) { Text("Skip") }
        }
        AnimatedContent(page, label = "intro") { index ->
            Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
                Surface(shape = MaterialTheme.shapes.extraLarge, color = colors.secondaryContainer) {
                    Box(Modifier.fillMaxWidth().heightIn(min = 220.dp, max = 340.dp).aspectRatio(1.05f), contentAlignment = Alignment.Center) {
                        Canvas(Modifier.fillMaxSize()) {
                            val r = size.minDimension
                            drawCircle(colors.primary.copy(alpha = .12f), r * .39f, Offset(size.width * .76f, size.height * .22f))
                            drawCircle(colors.tertiary.copy(alpha = .17f), r * .32f, Offset(size.width * .18f, size.height * .82f))
                            drawCircle(colors.primary.copy(alpha = .35f), r * .36f, style = Stroke(width = 1.dp.toPx()))
                        }
                        Surface(shape = CircleShape, color = colors.surface, modifier = Modifier.size(128.dp)) {
                            Box(contentAlignment = Alignment.Center) { Icon(listOf(Icons.Outlined.ShoppingBag, Icons.Outlined.FavoriteBorder, Icons.Outlined.LocalShipping)[index], null, Modifier.size(64.dp), tint = colors.primary) }
                        }
                        Text("NOVA / 0${index + 1}", Modifier.align(Alignment.TopStart).padding(20.dp), style = MaterialTheme.typography.labelMedium, color = colors.onSecondaryContainer)
                    }
                }
                Text(labels[index], style = MaterialTheme.typography.labelLarge, color = colors.primary)
                Text(titles[index], style = MaterialTheme.typography.displaySmall)
                Text(descriptions[index], style = MaterialTheme.typography.bodyLarge, color = colors.onSurfaceVariant)
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
            repeat(3) { index -> Box(Modifier.weight(1f).height(4.dp).background(if (index <= page) colors.primary else colors.outlineVariant, CircleShape)) }
            Text("0${page + 1} / 03", style = MaterialTheme.typography.labelMedium, color = colors.primary)
        }
        Button(onClick = { if (page == 2) finish() else page++ }, modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp)) { Text(if (page == 2) "Start exploring" else "Continue") }
    }
}
