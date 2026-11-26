package com.example.findit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.findit.data.local.AppDatabase
import com.example.findit.data.repository.FindItRepository
import com.example.findit.navigation.NavGraph
import com.example.findit.ui.theme.FindItTheme
import com.example.findit.ui.viewmodel.AuthViewModel
import com.example.findit.ui.viewmodel.AuthViewModelFactory
import com.example.findit.ui.viewmodel.ItemViewModel
import com.example.findit.ui.viewmodel.ItemViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = AppDatabase.getDatabase(applicationContext)
        val repository = FindItRepository(database.itemDao(), database.userDao(), applicationContext)

        val authViewModel: AuthViewModel by viewModels { AuthViewModelFactory(repository) }
        val itemViewModel: ItemViewModel by viewModels { ItemViewModelFactory(repository) }

        setContent {
            FindItTheme {
                NavGraph(
                    authViewModel = authViewModel,
                    itemViewModel = itemViewModel
                )
            }
        }
    }
}
