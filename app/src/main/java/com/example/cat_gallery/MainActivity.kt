package com.example.cat_gallery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.cat_gallery.ui.CatViewModel
import com.example.cat_gallery.ui.screens.CatDetailScreen
import com.example.cat_gallery.ui.screens.CatListScreen
import com.example.cat_gallery.ui.screens.ProfileScreen
import com.example.cat_gallery.ui.theme.Cat_GalleryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Cat_GalleryTheme(dynamicColor = false) {
                CatApp()
            }
        }
    }
}

@Composable
fun CatApp() {
    val navController = rememberNavController()
    val viewModel: CatViewModel = viewModel()

    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            CatListScreen(
                viewModel = viewModel,
                onCatClick = { breedId ->
                    navController.navigate("detail/$breedId")
                },
                onProfileClick = {
                    navController.navigate("profile")
                }
            )
        }
        composable(
            route = "detail/{breedId}",
            arguments = listOf(navArgument("breedId") { type = NavType.StringType })
        ) { backStackEntry ->
            val breedId = backStackEntry.arguments?.getString("breedId") ?: ""
            CatDetailScreen(
                breedId = breedId,
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable("profile") {
            ProfileScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
