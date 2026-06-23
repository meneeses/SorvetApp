package com.joao.sorvetapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.rememberNavController
import com.joao.sorvetapp.navigation.NavGraph
import com.joao.sorvetapp.ui.theme.SorvetAppTheme
import com.joao.sorvetapp.viewmodel.ProductViewModel
import com.joao.sorvetapp.viewmodel.ProductViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val app = application as SorvetApp
        val dao = app.database.productDao()
        val factory = ProductViewModelFactory(dao)
        val viewModel = ViewModelProvider(this, factory)[ProductViewModel::class.java]

        setContent {
            SorvetAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    val navController = rememberNavController()
                    NavGraph(
                        navController = navController,
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}
