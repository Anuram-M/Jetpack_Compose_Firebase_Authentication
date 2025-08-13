package com.ram.jetpack_compose_firebase_authentication.composables

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.ram.jetpack_compose_firebase_authentication.AuthState
import com.ram.jetpack_compose_firebase_authentication.AuthViewModel
import com.ram.jetpack_compose_firebase_authentication.Screens
import com.ram.jetpack_compose_firebase_authentication.ui.theme.Jetpack_Compose_Firebase_AuthenticationTheme
import com.ram.jetpack_compose_firebase_authentication.ui.theme.lightGrey

@Composable
fun SignUpComposable(navController: NavController, authViewModel: AuthViewModel) {

    val authState = authViewModel.authState.observeAsState()
    val context = LocalContext.current.applicationContext
    var userMail by remember {
        mutableStateOf("")
    }
    var userName by remember {
        mutableStateOf("")
    }
    var password by remember {
        mutableStateOf("")
    }
    var confirmPassword by remember {
        mutableStateOf("")
    }

    LaunchedEffect(authState.value) {
        when (authState.value) {
            is AuthState.Authenticated -> {
                navController.navigate(Screens.HomeComposable.screen)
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

            }

            else -> {

            }
        }
    }

    Box {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .background(color = lightGrey),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .systemBarsPadding()
                        .background(Color.White)
                        .padding(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        modifier = Modifier.padding(top = 5.dp),
                        text = "SignUp",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = userMail,
                        onValueChange = { email -> userMail = email },
                        label = { Text(text = "Email") })

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = userName,
                        onValueChange = { name -> userName = name },
                        label = { Text(text = "Username") })

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = password,
                        onValueChange = { pass -> password = pass },
                        label = { Text(text = "Password") })

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = confirmPassword,
                        onValueChange = { pass -> confirmPassword = pass },
                        label = { Text(text = "Confirm Password") })

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(0.dp)
                            .align(Alignment.Start), verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(checked = true, onCheckedChange = {})
                        Text(text = "Remember Me")
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        modifier = Modifier
                            .height(40.dp)
                            .fillMaxWidth(),
                        onClick = {
                            if(!userMail.isNullOrEmpty() && !password.isNullOrEmpty()) {
                                authViewModel.registerUser(userMail, password)
                            } else {
                                Toast.makeText(context, "Please enter the email and password for loging", Toast.LENGTH_SHORT).show()
                            }
                        },
                        enabled = authState.value != AuthState.Loading
                    ) {
                        Text(text = "Register", fontSize = 20.sp)
                    }
                }
            }
        }

        Text(
            text = "Already have an account? Login here", modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 20.dp), color = Color.Blue
        )
    }


}


@SuppressLint("ViewModelConstructorInComposable")
@Preview
@Composable
fun PreviewSignup() {
    val navController = rememberNavController()
    val authViewModel = AuthViewModel()
    Jetpack_Compose_Firebase_AuthenticationTheme {
        SignUpComposable(navController, authViewModel)
    }
}