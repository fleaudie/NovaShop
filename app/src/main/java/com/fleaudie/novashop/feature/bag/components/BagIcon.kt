package com.fleaudie.novashop.feature.bag.components
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.runtime.Composable
import com.fleaudie.novashop.core.designsystem.components.rememberChangePulse
@Composable fun BagIcon(count: Int, open: () -> Unit) {
    IconButton(onClick = open) { BadgedBox(badge = { if (count > 0) Badge(modifier = rememberChangePulse(count)) { Text(if (count > 99) "99+" else count.toString()) } }) { Icon(Icons.Outlined.ShoppingBag, "Shopping bag, $count items") } }
}
