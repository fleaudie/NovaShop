package com.fleaudie.novashop.core.designsystem.components
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp

@Composable fun NovaBottomBar(selected: Int, onSelect: (Int) -> Unit) {
    val labels = listOf("Home", "Explore", "Saved", "Profile")
    val icons = listOf(Icons.Outlined.Home, Icons.Outlined.Search, Icons.Outlined.FavoriteBorder, Icons.Outlined.Person)
    Surface(color = MaterialTheme.colorScheme.surface) {
        Row(Modifier.fillMaxWidth().navigationBarsPadding().padding(horizontal = 12.dp, vertical = 8.dp).selectableGroup()) {
            labels.forEachIndexed { index, label ->
                val active = selected == index
                val tint = if (active) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                Column(Modifier.weight(1f).clip(RoundedCornerShape(16.dp)).selectable(active, role = Role.Tab, onClick = { onSelect(index) }).padding(vertical = 6.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Box(Modifier.size(48.dp, 32.dp).background(if (active) MaterialTheme.colorScheme.secondaryContainer else Color.Transparent, RoundedCornerShape(16.dp)), contentAlignment = Alignment.Center) { Icon(icons[index], null, tint = tint) }
                    Text(label, style = MaterialTheme.typography.labelSmall, color = tint)
                }
            }
        }
    }
}
