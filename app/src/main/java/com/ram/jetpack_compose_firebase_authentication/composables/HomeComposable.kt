package com.ram.jetpack_compose_firebase_authentication.composables

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.ram.jetpack_compose_firebase_authentication.AuthState
import com.ram.jetpack_compose_firebase_authentication.AuthViewModel
import com.ram.jetpack_compose_firebase_authentication.Screens

@Composable
fun HomeComposable(navController: NavController, authViewModel: AuthViewModel){

    val context = LocalContext.current.applicationContext
    val authState = authViewModel.authState.observeAsState()
    LaunchedEffect(authState.value) {
        when (authState.value) {
            is AuthState.Authenticated -> {

            }

            is AuthState.Error -> {
                Toast.makeText(
                    context,
                    (authState.value as AuthState.Error).message,
                    Toast.LENGTH_SHORT
                ).show()
            }

            is AuthState.Loading -> {

            }

            is AuthState.UnAuthenticated -> {
               navController.navigate(Screens.LoginComposable.screen)
            }

            else -> {

            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Text(text = "Home", fontSize = 22.sp, color = Color.Red, modifier = Modifier.align(Alignment.Center))
        Button(
            modifier = Modifier.align(Alignment.BottomCenter),
            onClick = {
            authViewModel.signoutUser()
        },
            enabled = authState.value != AuthState.Loading) {
            Text(text = "Logout", fontSize = 22.sp)
        }
    }
}

