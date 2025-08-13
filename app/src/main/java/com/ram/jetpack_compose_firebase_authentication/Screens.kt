package com.ram.jetpack_compose_firebase_authentication

sealed class Screens(val screen : String) {
    data object SignUpComposable : Screens("signup")
    data object LoginComposable : Screens("login")
    data object HomeComposable : Screens("home")
}