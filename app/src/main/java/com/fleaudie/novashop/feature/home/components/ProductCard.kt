package com.fleaudie.novashop.feature.home.components
import android.content.Context
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.ui.draw.scale
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.foundation.selection.selectable
import androidx.compose.ui.semantics.Role
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.*
import kotlinx.coroutines.delay
import com.fleaudie.novashop.feature.home.PreviewProduct
import com.fleaudie.novashop.feature.home.photo

@Composable fun ProductCard(product: PreviewProduct, isSaved: Boolean, onToggle: () -> Unit) {
 val colors=MaterialTheme.colorScheme
 val haptic=LocalHapticFeedback.current
Column(verticalArrangement=Arrangement.spacedBy(6.dp)){Box(Modifier.fillMaxWidth().aspectRatio(1.05f).clip(RoundedCornerShape(18.dp)).background(colors.secondaryContainer)){AsyncImage(model=photo(product.image),contentDescription=product.name,modifier=Modifier.fillMaxSize().padding(4.dp),contentScale=ContentScale.Fit,error=androidx.compose.ui.res.painterResource(android.R.drawable.ic_menu_gallery));val heartScale by animateFloatAsState(if(isSaved) 1.16f else 1f, spring(dampingRatio=Spring.DampingRatioMediumBouncy),label="favorite");IconButton(onClick={haptic.performHapticFeedback(HapticFeedbackType.LongPress);onToggle()},modifier=Modifier.align(Alignment.TopEnd)){Icon(if(isSaved) Icons.Outlined.Favorite else Icons.Outlined.FavoriteBorder,if(isSaved) "Remove favorite" else "Save favorite",modifier=Modifier.scale(heartScale),tint=colors.primary)}};Text(product.category.uppercase(),fontSize=10.sp,letterSpacing=1.sp,color=colors.onSurfaceVariant);Text(product.name,fontWeight=FontWeight.Medium);Text(product.price,fontWeight=FontWeight.Bold)}
}
