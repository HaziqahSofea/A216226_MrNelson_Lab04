package com.example.a216226_nelson_lab4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.a216226_nelson_lab4.ui.theme.BiodiversityTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BiodiversityTheme {
                AppNavigation()
            }
        }
    }
}

sealed class Screen(val route: String) {
    object Form : Screen("form")
    object Preview : Screen("preview")
    object RSVP : Screen("rsvp")
    object Home : Screen("homepage")
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val viewModel: EventViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Form.route
    ) {
        composable(Screen.Form.route) { FormScreen(navController, viewModel) }
        composable(Screen.Preview.route) { PreviewScreen(navController, viewModel) }
        composable(Screen.RSVP.route) { RSVPScreen(navController, viewModel) }

        // 2. Add this composable block for the homepage
        composable(Screen.Home.route) {
            HomepageScreen(navController, viewModel)
        }
    }
}

@Preview(showBackground = true, device = "spec:width=1080px,height=2340px,dpi=440")
@Composable
fun AppNavigationPreview() {
    BiodiversityTheme {
        AppNavigation()
    }
}
