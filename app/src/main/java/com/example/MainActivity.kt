package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.data.local.AppDatabase
import com.example.data.repository.MenuRepository
import com.example.ui.MainScreen
import com.example.ui.MenuViewModel
import com.example.ui.MenuViewModelFactory
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {

  private val database by lazy { AppDatabase.getDatabase(this, lifecycleScope) }
  private val repository by lazy {
    MenuRepository(
      menuItemDao = database.menuItemDao(),
      waitersCallDao = database.waitersCallDao(),
      orderHistoryDao = database.orderHistoryDao()
    )
  }
  private val viewModel: MenuViewModel by viewModels {
    MenuViewModelFactory(repository)
  }

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        MainScreen(viewModel = viewModel)
      }
    }
  }
}
