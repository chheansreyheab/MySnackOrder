package com.example.mysnackorder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mysnackorder.model.Snacks
import com.example.mysnackorder.theme.MySnackOrderTheme

class MainActivity : ComponentActivity() {

    // Sample data: could be replaced by ViewModel later
    private val snackList = listOf(
        Snacks(1, "Chips", "Crunchy potato chips"),
        Snacks(2, "Cookies", "Chocolate chip cookies"),
        Snacks(3, "Soda", "Refreshing soda drink"),
        Snacks(4, "Popcorn", "Movie theater popcorn"),
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MySnackOrderTheme {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = "home") {
                    composable("home") {
                        SnackHomeScreen(
                            onSnackClick = { snack ->
                                navController.navigate("detail/${snack.id}")
                            }
                        )
                    }

                    composable(
                        route = "detail/{snackId}",
                        arguments = listOf(navArgument("snackId") { type = NavType.LongType })
                    ) { backStackEntry ->
                        val snackId = backStackEntry.arguments?.getLong("snackId")
                        val snack = snackList.find { it.id == snackId }

                        snack?.let {
                            SnackDetailScreen(snack = it)
                        } ?: Text("Snack not found")
                    }
                }
            }
        }
    }
}
