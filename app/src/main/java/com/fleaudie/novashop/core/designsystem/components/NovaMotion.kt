package com.fleaudie.novashop.core.designsystem.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale

@Composable
fun rememberChangePulse(value: Any): Modifier {
    val animation = remember { Animatable(1f) }
    var previous by remember { mutableStateOf(value) }
    LaunchedEffect(value) {
        if (previous != value) {
            previous = value
            animation.snapTo(1f)
            animation.animateTo(1.16f, tween(100))
            animation.animateTo(1f, tween(150))
        }
    }
    return Modifier.scale(animation.value)
}
