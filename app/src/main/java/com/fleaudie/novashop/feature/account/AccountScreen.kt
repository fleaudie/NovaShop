package com.fleaudie.novashop.feature.account
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fleaudie.novashop.domain.model.*
@Composable fun AccountScreen(mode: String, state: AccountUiState, action: (AccountAction) -> Unit, back: () -> Unit, orders: () -> Unit, edit: () -> Unit, addresses: () -> Unit, settings: () -> Unit = {}) {
    Column(Modifier.fillMaxSize().imePadding().verticalScroll(rememberScrollState()).padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        if (mode != "Profile") IconButton(back, enabled = !state.busy) { Icon(Icons.Outlined.ArrowBack, "Back") }
        Text("THE PERSONAL EDIT", letterSpacing = 2.sp, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
        Text(mode, style = MaterialTheme.typography.headlineLarge)
        state.error?.let { Text(it, color = MaterialTheme.colorScheme.error); TextButton(onClick = { action(AccountAction.Retry) }) { Text("Reload") } }
        if (state.loading) { CircularProgressIndicator(); return@Column }
        val profile = state.account.profile
        when(mode) {
            "Profile" -> {
                Surface(shape = MaterialTheme.shapes.large, color = MaterialTheme.colorScheme.secondaryContainer, modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primary, modifier = Modifier.size(64.dp)) { Box(contentAlignment = Alignment.Center) { Text((profile.first.take(1)+profile.last.take(1)).uppercase().ifBlank { "N" }, style = MaterialTheme.typography.headlineMedium) } }
                        Text(profile.name.ifBlank { "Welcome to NovaShop" }, style = MaterialTheme.typography.headlineSmall)
                        Text(profile.email.ifBlank { "Make your shopping experience yours." }, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSecondaryContainer)
                        OutlinedButton(onClick = edit, modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)) { Text("Edit profile") }
                    }
                }
                AccountLink("My orders", "Your purchases and order history", orders)
                AccountLink("Saved addresses", "${state.account.addresses.size} saved delivery addresses", addresses)
                AccountLink("Settings", "Appearance, privacy and app information", settings)
                Text("LOCAL DEMO ACCOUNT", style = MaterialTheme.typography.labelSmall)
                Text("Your profile is stored on this device. No sign-in or real payment is required.", style = MaterialTheme.typography.bodySmall)
            }
            "Edit profile" -> {
                var draft by remember { mutableStateOf(profile) }
                var validate by remember { mutableStateOf(false) }
                LaunchedEffect(state.saved) { if (state.saved) back() }
                AccountField("First name", draft.first) { draft = draft.copy(first = it) }
                AccountField("Last name", draft.last) { draft = draft.copy(last = it) }
                AccountField("Email", draft.email) { draft = draft.copy(email = it) }
                AccountField("Phone", draft.phone) { draft = draft.copy(phone = it) }
                if (validate && !draft.valid()) Text("Enter both names, a valid email and phone number.", color = MaterialTheme.colorScheme.error)
                Button(onClick = { validate = true; if (draft.valid()) action(AccountAction.SaveProfile(draft)) }, enabled = !state.busy, modifier = Modifier.fillMaxWidth()) { Text("Save profile") }
            }
            else -> {
                var draft by remember { mutableStateOf<SavedAddress?>(null) }
                var deleting by remember { mutableStateOf<SavedAddress?>(null) }
                var validate by remember { mutableStateOf(false) }
                var awaitingSave by remember { mutableStateOf(false) }
                LaunchedEffect(state.saved, state.busy) { if (awaitingSave && state.saved && !state.busy) { draft = null; awaitingSave = false } }
                val current = draft
                if (current != null) {
                    AccountField("Address label (Home, Work…)", current.label) { draft = current.copy(label = it) }
                    AddressField.entries.forEach { field -> AccountField(field.name, current.address.value(field), validate && field in current.address.errors()) { draft = current.copy(address = current.address.change(field,it)) } }
                    Row(verticalAlignment = Alignment.CenterVertically) { Checkbox(current.primary, { draft = current.copy(primary = it) }); Text("Default delivery address") }
                    if (validate && (current.label.isBlank() || current.address.errors().isNotEmpty())) Text("Complete all fields with valid delivery details.", color = MaterialTheme.colorScheme.error)
                    Button(onClick = { validate = true; if (current.label.isNotBlank() && current.address.errors().isEmpty()) { awaitingSave = true; action(AccountAction.SaveAddress(current)) } }, enabled = !state.busy, modifier = Modifier.fillMaxWidth()) { Text("Save address") }
                    TextButton(onClick = { draft = null; awaitingSave = false }, enabled = !state.busy) { Text("Cancel") }
                } else {
                    if (state.account.addresses.isEmpty()) Text("No saved addresses yet. Add a delivery address for faster checkout.")
                    state.account.addresses.forEach { item ->
                        OutlinedCard(Modifier.fillMaxWidth()) { Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(item.label, style = MaterialTheme.typography.titleLarge)
                            if (item.primary) Text("DEFAULT ADDRESS", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelSmall)
                            Text(item.address.name); Text(item.address.street); Text("${item.address.city}, ${item.address.postalCode}, ${item.address.country}"); Text(item.address.email)
                            Row { TextButton(onClick = { validate = false; draft = item }, enabled = !state.busy) { Text("Edit") }; TextButton(onClick = { deleting = item }, enabled = !state.busy) { Text("Delete") } }
                            if (!item.primary) TextButton(onClick = { action(AccountAction.Primary(item.id)) }, enabled = !state.busy) { Text("Set as default") }
                        } }
                    }
                    Button(onClick = { validate = false; draft = SavedAddress(address = DeliveryAddress(name = profile.name, email = profile.email), primary = state.account.addresses.isEmpty()) }, enabled = !state.busy, modifier = Modifier.fillMaxWidth()) { Text("Add address") }
                }
                deleting?.let { item -> AlertDialog(onDismissRequest = { deleting = null }, title = { Text("Delete address?") }, text = { Text("Remove ${item.label} from your saved addresses?") }, confirmButton = { TextButton(onClick = { deleting = null; action(AccountAction.Delete(item.id)) }) { Text("Delete") } }, dismissButton = { TextButton(onClick = { deleting = null }) { Text("Keep address") } }) }
            }
        }
        if (state.busy) LinearProgressIndicator(Modifier.fillMaxWidth())
    }
}
@Composable private fun AccountField(label: String, value: String, error: Boolean = false, change: (String) -> Unit) { OutlinedTextField(value, { change(it.take(200)) }, label = { Text(label) }, singleLine = true, isError = error, modifier = Modifier.fillMaxWidth()) }
@Composable private fun AccountLink(title: String, subtitle: String, click: () -> Unit) { OutlinedCard(onClick = click, modifier = Modifier.fillMaxWidth()) { Row(Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) { Surface(shape = CircleShape, color = MaterialTheme.colorScheme.secondaryContainer, modifier = Modifier.size(44.dp)) { Box(contentAlignment = Alignment.Center) { Icon(when(title) { "My orders" -> Icons.Outlined.ShoppingBag; "Saved addresses" -> Icons.Outlined.LocalShipping; else -> Icons.Outlined.Settings }, null, tint = MaterialTheme.colorScheme.onSecondaryContainer) } }; Column(Modifier.weight(1f).padding(horizontal = 12.dp)) { Text(title, style = MaterialTheme.typography.titleMedium); Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant) }; Icon(Icons.Outlined.ChevronRight, null) } } }
