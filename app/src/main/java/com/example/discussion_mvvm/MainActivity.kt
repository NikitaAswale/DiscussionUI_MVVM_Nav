package com.example.discussion_mvvm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.discussion_mvvm.ui.theme.Discussion_MVVMTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Discussion_MVVMTheme {
                NavComponent()
            }
        }
    }
}

@Composable
fun NavComponent(){

    val navController = rememberNavController() // to define the state of the navigation

    NavHost(navController = navController, startDestination = "Screen1")
    {
        composable("Screen1") {
            TheGallery(navController = navController)
        }

        composable("Screen2/{postId}") { backStackEntry ->
            val postId = backStackEntry.arguments?.getString("postId")?.toIntOrNull() ?: 1
            Discussion_UI(navController = navController, postId = postId)
        }

        composable("Screen3"){
            Profile(navController = navController)
        }

    }
}
