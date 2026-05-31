package com.example.conveniencestoreapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.conveniencestoreapp.ui.theme.ConvenienceStoreappTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ConvenienceStoreappTheme {
                // Initialize ViewModel with the Database Dao
                val context = androidx.compose.ui.platform.LocalContext.current
                val application = context.applicationContext as StoreApplication
                val storeViewModel: StoreViewModel = viewModel(
                    factory = StoreViewModelFactory(application.database.itemDao())
                )
                
                var currentScreen by remember { mutableStateOf("home") }
                var itemToEdit by remember { mutableStateOf<Item?>(null) }

                // 3. The Navigation "Switch"
                when (currentScreen) {
                    "home" -> HomeScreen(
                        viewModel = storeViewModel,
                        onNavigateToAdd = { 
                            itemToEdit = null
                            currentScreen = "add_item" 
                        },
                        onNavigateToCheckout = { currentScreen = "checkout" },
                        onNavigateToEdit = { item ->
                            itemToEdit = item
                            currentScreen = "add_item"
                        }
                    )
                    "add_item" -> AddItemScreen(
                        viewModel = storeViewModel,
                        onBack = { currentScreen = "home" },
                        itemToEdit = itemToEdit
                    )
                    "checkout" -> CheckoutScreen(
                        viewModel = storeViewModel,
                        onBack = { currentScreen = "home" }
                    )
                }
            }
        }
    }
}
