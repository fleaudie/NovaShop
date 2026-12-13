package com.fleaudie.novashop.feature.checkout
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fleaudie.novashop.domain.model.*
import com.fleaudie.novashop.feature.checkout.components.*
import com.fleaudie.novashop.feature.bag.components.money
@Composable fun CheckoutScreen(state: CheckoutUiState, action: (CheckoutAction) -> Unit, back: () -> Unit) {
    val scroll = rememberScrollState()
    LaunchedEffect(state.review) { scroll.scrollTo(0) }
    Column(Modifier.fillMaxSize().imePadding().padding(horizontal = 20.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) { IconButton(back, enabled = !state.submitting) { Icon(Icons.Outlined.ArrowBack, "Back") }; Text("THE FINAL EDIT", letterSpacing = 2.sp, style = MaterialTheme.typography.labelMedium) }
        Text(if (state.review) "Review your order" else "Checkout", style = MaterialTheme.typography.headlineLarge)
        Text(if (state.review) "02 / 02 · Review" else "01 / 02 · Delivery & payment", color = MaterialTheme.colorScheme.primary)
        Row(Modifier.fillMaxWidth().padding(top = 12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            LinearProgressIndicator(progress = { 1f }, modifier = Modifier.weight(1f))
            LinearProgressIndicator(progress = { if (state.review) 1f else 0f }, modifier = Modifier.weight(1f))
        }
        when {
            state.loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
            state.error != null -> Column { Text(state.error, color = MaterialTheme.colorScheme.error); Button(onClick = { action(CheckoutAction.Retry) }) { Text("Retry") } }
            state.items.isEmpty() -> Column { Text("Your bag is empty."); Button(onClick = back) { Text("Return to bag") } }
            else -> {
                Column(Modifier.weight(1f).verticalScroll(scroll).padding(vertical = 16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    state.orderError?.let { Text(it, color = MaterialTheme.colorScheme.error) }
                    if (!state.stockValid) Text("Some quantities exceed the last known stock. Return to your bag.", color = MaterialTheme.colorScheme.error)
                    if (state.review) {
                        CheckoutSection("Deliver to") {
                            Text(state.address.name); Text(state.address.street); Text("${state.address.city}, ${state.address.postalCode}, ${state.address.country}"); Text(state.address.email)
                            Text("${state.delivery.name} delivery · ${if (state.payment == DemoPayment.DemoCard) "Demo card" else "Pay on delivery (demo)"}")
                            TextButton(onClick = { action(CheckoutAction.Edit) }, enabled = !state.submitting) { Text("Edit details") }
                        }
                        CheckoutSection("Your selections") { state.items.forEach { item -> Text("${item.quantity} × ${item.title}"); Text(money(item.subtotal - item.discount), color = MaterialTheme.colorScheme.primary) } }
                    } else {
                        CheckoutSection("Delivery address") {
                            state.accountError?.let { Text(it, color = MaterialTheme.colorScheme.error) }
                            if (state.savedAddresses.isNotEmpty()) {
                                Text("Saved addresses", style = MaterialTheme.typography.titleSmall)
                                state.savedAddresses.forEach { saved -> CheckoutChoice(saved.label + if (saved.primary) " · Default" else "", saved.address.street + ", " + saved.address.city, state.address == saved.address) { action(CheckoutAction.SelectAddress(saved)) } }
                                TextButton(onClick = { action(CheckoutAction.ManualAddress) }) { Text("Enter a different address") }
                            }
                            AddressField.entries.forEach { field ->
                                val label = when(field) { AddressField.Name -> "Full name"; AddressField.Email -> "Email"; AddressField.Street -> "Street address"; AddressField.City -> "City"; AddressField.PostalCode -> "Postal code"; AddressField.Country -> "Country" }
                                OutlinedTextField(value = state.address.value(field), onValueChange = { action(CheckoutAction.Address(field, it)) }, label = { Text(label) }, singleLine = true, modifier = Modifier.fillMaxWidth(), isError = field in state.addressErrors, supportingText = { state.addressErrors[field]?.let { Text(it) } }, keyboardOptions = KeyboardOptions(keyboardType = if (field == AddressField.Email) KeyboardType.Email else KeyboardType.Text))
                            }
                        }
                        CheckoutSection("Delivery method") {
                            CheckoutChoice("Standard", "3–5 business days · Free from $75", state.delivery == DeliveryMethod.Standard) { action(CheckoutAction.Delivery(DeliveryMethod.Standard)) }
                            CheckoutChoice("Express", "1–2 business days · $9.99", state.delivery == DeliveryMethod.Express) { action(CheckoutAction.Delivery(DeliveryMethod.Express)) }
                        }
                        CheckoutSection("Payment method") {
                            Text("Demo checkout · No real payment or card details required.", style = MaterialTheme.typography.bodySmall)
                            CheckoutChoice("Demo card", "Simulated card payment", state.payment == DemoPayment.DemoCard) { action(CheckoutAction.Payment(DemoPayment.DemoCard)) }
                            CheckoutChoice("Pay on delivery", "Simulated cash on delivery", state.payment == DemoPayment.PayOnDelivery) { action(CheckoutAction.Payment(DemoPayment.PayOnDelivery)) }
                        }
                        CheckoutSection("A little extra") {
                            if (state.promoApplied) { Text("NOVA10 applied · 10% off"); TextButton(onClick = { action(CheckoutAction.RemovePromo) }) { Text("Remove code") } }
                            else { OutlinedTextField(state.promoInput, { action(CheckoutAction.Promo(it)) }, label = { Text("Promo code") }, singleLine = true, modifier = Modifier.fillMaxWidth(), isError = state.promoError != null); state.promoError?.let { Text(it, color = MaterialTheme.colorScheme.error) }; TextButton(onClick = { action(CheckoutAction.ApplyPromo) }) { Text("Apply code") }; Text("Try NOVA10 for 10% off.", style = MaterialTheme.typography.bodySmall) }
                        }
                    }
                    CheckoutSummary(state.totals)
                    Text("Demo store · Prices and stock are checked online before placing your order.", style = MaterialTheme.typography.bodySmall)
                }
                Surface(color = MaterialTheme.colorScheme.surface) {
                    Column(Modifier.fillMaxWidth().padding(vertical = 12.dp)) {
                        Button(onClick = { action(if (state.review) CheckoutAction.PlaceOrder else CheckoutAction.Review) }, enabled = !state.submitting && state.stockValid, modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp)) {
                            if (state.submitting) { CircularProgressIndicator(Modifier.size(18.dp), strokeWidth = 2.dp); Spacer(Modifier.width(8.dp)); Text("Verifying order…") }
                            else Text(if (state.review) "Place demo order · ${money(state.totals.total)}" else "Review order · ${money(state.totals.total)}")
                        }
                    }
                }
            }
        }
    }
}
