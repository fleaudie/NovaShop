package com.fleaudie.novashop
import android.os.Bundle
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.SystemBarStyle
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.hilt.navigation.compose.hiltViewModel
import com.fleaudie.novashop.core.designsystem.NovaTheme
import com.fleaudie.novashop.core.navigation.NovaApp
import com.fleaudie.novashop.domain.model.Appearance
import com.fleaudie.novashop.feature.settings.SettingsViewModel
@dagger.hilt.android.AndroidEntryPoint
class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  installSplashScreen()
  super.onCreate(savedInstanceState)
  enableEdgeToEdge()
  setContent {
   val settings: SettingsViewModel = hiltViewModel()
   val state by settings.state.collectAsStateWithLifecycle()
   val dark = when(state.appearance) {
    Appearance.SYSTEM -> isSystemInDarkTheme()
    Appearance.LIGHT -> false
    Appearance.DARK -> true
   }
   SideEffect {
    val style = if (dark) SystemBarStyle.dark(android.graphics.Color.TRANSPARENT) else SystemBarStyle.light(android.graphics.Color.TRANSPARENT, android.graphics.Color.TRANSPARENT)
    enableEdgeToEdge(statusBarStyle = style, navigationBarStyle = style)
   }
   NovaTheme(darkTheme = dark) { NovaApp(settings = settings) }
  }
 }
}
