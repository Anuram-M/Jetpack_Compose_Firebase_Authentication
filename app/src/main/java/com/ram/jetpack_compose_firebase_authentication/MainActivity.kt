package com.ram.jetpack_compose_firebase_authentication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ram.jetpack_compose_firebase_authentication.composables.HomeComposable
import com.ram.jetpack_compose_firebase_authentication.composables.LoginComposable
import com.ram.jetpack_compose_firebase_authentication.composables.SignUpComposable
import com.ram.jetpack_compose_firebase_authentication.ui.theme.Jetpack_Compose_Firebase_AuthenticationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val authViewModel: AuthViewModel by viewModels()
        setContent {
            Jetpack_Compose_Firebase_AuthenticationTheme {
                Scaffold(modifier = Modifier.fillMaxSize().systemBarsPadding().background(Color.Black), containerColor = Color.Black) { innerPadding ->
                    NavControllerComposable(modifier = Modifier.padding(innerPadding), authViewModel = authViewModel)
                }
            }
        }
    }
}


@Composable
fun NavControllerComposable(modifier: Modifier = Modifier, authViewModel: AuthViewModel) {

    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screens.LoginComposable.screen) {
        composable(Screens.SignUpComposable.screen) {
            SignUpComposable(navController, authViewModel)
        }
        composable(Screens.LoginComposable.screen) {
            LoginComposable(navController, authViewModel)
        }
        composable(Screens.HomeComposable.screen) {
            HomeComposable(navController, authViewModel)
        }
    }

}