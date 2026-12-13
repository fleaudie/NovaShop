package com.fleaudie.novashop.feature.home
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
import com.fleaudie.novashop.feature.home.components.ProductCard

@Composable fun HomeScreen(state: HomeUiState, onAction: (HomeAction) -> Unit, openBag: () -> Unit) {
 val category=state.category
 val query=state.query
 val saved=state.saved
 val products=state.products
 val colors=MaterialTheme.colorScheme
 LazyVerticalGrid(columns=GridCells.Adaptive(150.dp),contentPadding=PaddingValues(20.dp),horizontalArrangement=Arrangement.spacedBy(12.dp),verticalArrangement=Arrangement.spacedBy(14.dp)){
 item(span={GridItemSpan(maxLineSpan)}){Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween,verticalAlignment=Alignment.CenterVertically){Column {Text("nova.shop",style=MaterialTheme.typography.headlineMedium,fontWeight=FontWeight.ExtraBold);Text("THE GOOD LIFE, CURATED",fontSize=10.sp,letterSpacing=1.5.sp,color=colors.onSurfaceVariant)};IconButton(onClick=openBag){Icon(Icons.Outlined.ShoppingBag,"Shopping bag")}}}
 item(span={GridItemSpan(maxLineSpan)}){OutlinedTextField(value=query,onValueChange={onAction(HomeAction.Search(it))},modifier=Modifier.fillMaxWidth(),singleLine=true,placeholder={Text("Find your everyday favorites")},leadingIcon={Icon(Icons.Outlined.Search,null)},trailingIcon={if(query.isNotEmpty()) IconButton(onClick={onAction(HomeAction.Search(""))}){Icon(Icons.Outlined.Close,"Clear search")}},shape=RoundedCornerShape(18.dp))}
 item(span={GridItemSpan(maxLineSpan)}){Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp)).background(colors.secondaryContainer).padding(16.dp),verticalAlignment=Alignment.CenterVertically){Column(Modifier.weight(1f),verticalArrangement=Arrangement.spacedBy(10.dp)){Text("THE EVERYDAY EDIT",fontSize=10.sp,letterSpacing=1.sp,fontWeight=FontWeight.Bold,color=colors.primary);Text("Little things.\nBetter living.",fontSize=24.sp,lineHeight=28.sp,fontWeight=FontWeight.ExtraBold,color=colors.onSecondaryContainer);Text("Thoughtfully curated essentials.",fontSize=13.sp,color=colors.onSecondaryContainer);TextButton(onClick={onAction(HomeAction.Reset)}){Text("Discover the edit",color=colors.primary)}};AsyncImage(model=photo("fragrances/calvin-klein-ck-one"),contentDescription="Fragrance collection",modifier=Modifier.weight(1f).aspectRatio(0.85f),contentScale=ContentScale.Fit)}}
 item(span={GridItemSpan(maxLineSpan)}){LazyRow(horizontalArrangement=Arrangement.spacedBy(8.dp)){items(listOf("All","Style","Tech","Home","Beauty")){name->FilterChip(selected=category==name,onClick={onAction(HomeAction.Category(name))},label={Text(name)})}}}
 item(span={GridItemSpan(maxLineSpan)}){Column {Text(if(category=="All") "Trending now" else category,style=MaterialTheme.typography.titleLarge);Text("Thoughtful finds for every day",color=colors.onSurfaceVariant,style=MaterialTheme.typography.bodyMedium)}}
 if(products.isEmpty()) item(span={GridItemSpan(maxLineSpan)}){Text("No matching products. Try another search.",modifier=Modifier.padding(vertical=24.dp),color=colors.onSurfaceVariant)}
 items(products,key={it.name}) { product -> ProductCard(product, product.name in saved) { onAction(HomeAction.ToggleFavorite(product.name)) } }
 }
}

