package com.fleaudie.novashop.feature.onboarding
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

@Composable fun OnboardingScreen(finish:()->Unit){
 var page by rememberSaveable { mutableIntStateOf(0) }
 val titles=listOf("Find your everyday favorites.","Make it yours.","Good things are in the bag.")
 val descriptions=listOf("Discover thoughtful essentials for a life well lived.","Save the pieces you love and explore at your own pace.","A simpler way to shop, from discovery to delivery.")
 Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),verticalArrangement=Arrangement.spacedBy(24.dp)){
 Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween,verticalAlignment=Alignment.CenterVertically){Text("nova.shop",style=MaterialTheme.typography.titleLarge);TextButton(onClick=finish){Text("Skip")}}
 AnimatedContent(page,label="intro") { index -> Column(verticalArrangement=Arrangement.spacedBy(20.dp)){ Box(Modifier.fillMaxWidth().aspectRatio(0.95f).background(MaterialTheme.colorScheme.secondaryContainer,RoundedCornerShape(32.dp)),contentAlignment=Alignment.Center){Icon(listOf(Icons.Outlined.ShoppingBag,Icons.Outlined.FavoriteBorder,Icons.Outlined.LocalShipping)[index],null,Modifier.size(120.dp),tint=MaterialTheme.colorScheme.primary)};Text(titles[index],style=MaterialTheme.typography.displaySmall);Text(descriptions[index],style=MaterialTheme.typography.bodyLarge,color=MaterialTheme.colorScheme.onSurfaceVariant)} }
 Text("0${page+1} / 03",color=MaterialTheme.colorScheme.primary)
 Button(onClick={if(page==2)finish() else page++},modifier=Modifier.fillMaxWidth().heightIn(min=56.dp)){Text(if(page==2)"Start exploring" else "Continue")}
 }
}

