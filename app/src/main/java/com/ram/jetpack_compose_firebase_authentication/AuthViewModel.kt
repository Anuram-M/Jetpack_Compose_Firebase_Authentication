package com.ram.jetpack_compose_firebase_authentication

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth

class AuthViewModel : ViewModel() {

    private val fAuth = FirebaseAuth.getInstance()

    var _authState = MutableLiveData<AuthState>()
    val authState : LiveData<AuthState> = _authState

    init {
        if(fAuth.currentUser == null) {
            _authState.value = AuthState.UnAuthenticated
        } else {
            _authState.value = AuthState.Authenticated
        }
    }

    fun registerUser(email: String ,password : String) {
        _authState.value = AuthState.Loading
        fAuth.createUserWithEmailAndPassword(email, password).addOnCompleteListener { task ->
            if(task.isSuccessful) {
                _authState.value = AuthState.Authenticated
            } else {
                _authState.value = AuthState.Error(task.exception?.message ?: "Some error happened.")
            }
        }
    }

    fun loginUser(email: String ,password : String) {
        _authState.value = AuthState.Loading
        fAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener { task ->
            if(task.isSuccessful) {
                _authState.value = AuthState.Authenticated
            } else {
                _authState.value = AuthState.Error(task.exception?.message ?: "Some error happened.")
            }
        }
    }

    fun signoutUser() {
        fAuth.signOut()
        _authState.value = AuthState.UnAuthenticated

    }

}