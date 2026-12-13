package com.fleaudie.novashop.core.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.core.tween
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.*
import com.fleaudie.novashop.feature.discovery.DiscoveryRoute
import androidx.navigation.toRoute
import com.fleaudie.novashop.feature.onboarding.*
import com.fleaudie.novashop.feature.common.PlaceholderScreen
import com.fleaudie.novashop.core.designsystem.components.NovaBottomBar

@Composable fun NovaApp(onboarding: OnboardingViewModel = viewModel(), settings: com.fleaudie.novashop.feature.settings.SettingsViewModel = androidx.hilt.navigation.compose.hiltViewModel()) {
    val seen by onboarding.seen.collectAsStateWithLifecycle()
    val error by onboarding.error.collectAsStateWithLifecycle()
    val bagModel: com.fleaudie.novashop.feature.bag.BagViewModel = androidx.hilt.navigation.compose.hiltViewModel()
    val checkoutModel: com.fleaudie.novashop.feature.checkout.CheckoutViewModel = androidx.hilt.navigation.compose.hiltViewModel()
    val bagState by bagModel.state.collectAsStateWithLifecycle()
    val nav = rememberNavController()
    val entry by nav.currentBackStackEntryAsState()
    val tabs = listOf(Home, Explore, Saved, Profile)
    val selected = tabs.indexOfFirst { entry?.destination?.hasRoute(it::class) == true }
    Scaffold(bottomBar = {
        if (selected >= 0) NovaBottomBar(selected) { index ->
            val options: androidx.navigation.NavOptionsBuilder.() -> Unit = { popUpTo<Home> { saveState = true }; launchSingleTop = true; restoreState = true }
            when (index) { 0 -> nav.navigate(Home, options); 1 -> nav.navigate(Explore, options); 2 -> nav.navigate(Saved, options); 3 -> nav.navigate(Profile, options) }
        }
    }) { padding ->
        NavHost(nav, startDestination = Splash, modifier = Modifier.padding(padding),
            enterTransition = { fadeIn(tween(180)) },
            exitTransition = { fadeOut(tween(120)) },
            popEnterTransition = { fadeIn(tween(180)) },
            popExitTransition = { fadeOut(tween(120)) }) {
            composable<Splash> {
                LaunchedEffect(seen) {
                    when (seen) {
                        true -> nav.navigate(Home) { popUpTo<Splash> { inclusive = true } }
                        false -> nav.navigate(Intro) { popUpTo<Splash> { inclusive = true } }
                        null -> Unit
                    }
                }
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    if (error) Button(onClick = onboarding::retry) { Text("Retry") }
                    else Text("nova.shop", style = MaterialTheme.typography.displaySmall, color = MaterialTheme.colorScheme.primary)
                }
            }
            composable<Intro> {
                LaunchedEffect(seen) { if (seen == true) nav.navigate(Home) { popUpTo<Intro> { inclusive = true } } }
                Column {
                    if (error) Text("Could not save preferences. Please try again.", color = MaterialTheme.colorScheme.error)
                    OnboardingScreen(onboarding::finish)
                }
            }
            composable<Home> { DiscoveryRoute(openProduct = { nav.navigate(ProductDetails(it)) }, mode = "Home", openSearch = { nav.navigate(Search) }, openCatalog = { nav.navigate(Catalog(it)) }, openBag = { nav.navigate(Bag) }, bagCount = bagState.count) }
            composable<Explore> { DiscoveryRoute(openProduct = { nav.navigate(ProductDetails(it)) }, mode = "Explore", openSearch = { nav.navigate(Search) }, openCatalog = { nav.navigate(Catalog(it)) }) }
            composable<Search> { DiscoveryRoute(openProduct = { nav.navigate(ProductDetails(it)) }, mode = "Search", back = { nav.popBackStack() }, openSearch = {}, openCatalog = { nav.navigate(Catalog(it)) }) }
            composable<Catalog> { entry -> DiscoveryRoute(openProduct = { nav.navigate(ProductDetails(it)) }, mode = "Catalog", category = entry.toRoute<Catalog>().category, back = { nav.popBackStack() }, openSearch = { nav.navigate(Search) }, openCatalog = { nav.navigate(Catalog(it)) }) }
            composable<ProductDetails> { com.fleaudie.novashop.feature.productdetail.ProductDetailRoute(back = { nav.popBackStack() }, openProduct = { nav.navigate(ProductDetails(it)) }, openBag = { nav.navigate(Bag) }, bagCount = bagState.count) }
            composable<Saved> { com.fleaudie.novashop.feature.saved.SavedRoute(openProduct = { nav.navigate(ProductDetails(it)) }, explore = { nav.navigate(Explore) { popUpTo<Home> { saveState = true }; launchSingleTop = true; restoreState = true } }) }
            composable<Profile> { com.fleaudie.novashop.feature.account.AccountRoute("Profile", {}, orders = { nav.navigate(Orders) }, edit = { nav.navigate(EditProfile) }, addresses = { nav.navigate(Addresses) }, settings = { nav.navigate(Settings) }) }
            composable<Settings> { com.fleaudie.novashop.feature.settings.SettingsRoute(settings, { nav.popBackStack() }, { nav.navigate(About) }, { nav.navigate(Privacy) }) }
            composable<About> { com.fleaudie.novashop.feature.settings.InformationScreen(false) { nav.popBackStack() } }
            composable<Privacy> { com.fleaudie.novashop.feature.settings.InformationScreen(true) { nav.popBackStack() } }
            composable<EditProfile> { com.fleaudie.novashop.feature.account.AccountRoute("Edit profile", { nav.popBackStack() }) }
            composable<Addresses> { com.fleaudie.novashop.feature.account.AccountRoute("Saved addresses", { nav.popBackStack() }) }
            composable<Orders> { com.fleaudie.novashop.feature.orders.OrdersRoute(back = { nav.popBackStack() }, open = { nav.navigate(OrderDetails(it)) }, bag = { nav.navigate(Bag) }) }
            composable<OrderDetails> { entry -> com.fleaudie.novashop.feature.orders.OrdersRoute(id = entry.toRoute<OrderDetails>().id, back = { nav.popBackStack() }, open = {}, bag = { nav.navigate(Bag) }) }
            composable<Bag> { com.fleaudie.novashop.feature.bag.BagRoute(bagModel, { nav.popBackStack() }, { nav.navigate(ProductDetails(it)) }, { nav.navigate(Checkout) { launchSingleTop = true } }) }
            composable<Checkout> { com.fleaudie.novashop.feature.checkout.CheckoutRoute(back = { nav.popBackStack() }, model = checkoutModel, openOrder = { id -> nav.navigate(OrderDetails(id)) { popUpTo<Home> { inclusive = false } } }, continueShopping = { nav.navigate(Home) { popUpTo<Home> { inclusive = true }; launchSingleTop = true } }) }
        }
    }
}
