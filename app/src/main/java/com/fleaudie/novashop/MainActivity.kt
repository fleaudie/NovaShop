package com.fleaudie.novashop
import android.os.Bundle
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.fleaudie.novashop.core.designsystem.NovaTheme
import com.fleaudie.novashop.core.navigation.NovaApp
@dagger.hilt.android.AndroidEntryPoint
class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  installSplashScreen()
  super.onCreate(savedInstanceState)
  enableEdgeToEdge()
  setContent { NovaTheme { NovaApp() } }
 }
}
