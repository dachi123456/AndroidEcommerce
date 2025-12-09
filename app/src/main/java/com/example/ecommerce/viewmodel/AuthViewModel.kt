package com.example.ecommerce.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommerce.model.UserModel
import com.example.ecommerce.repositories.AuthRepository
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
)
: ViewModel(){
    val currentUser = authRepository.currentUser
    fun logIn(email: String, password: String, onResult: (Boolean, String?) -> Unit) {
        viewModelScope.launch {
            try {
                authRepository.logIn(email, password, onResult)
                onResult(true, null)

            } catch (e: Exception) {
                onResult(false, e.localizedMessage ?: "something went wrong")
            }
        }
    }
    fun signUp(email: String, name:String,profileUrl:String = "", password: String, onResult:(Boolean, String?) -> Unit){
        viewModelScope.launch {
            try {
                authRepository.signUp(email,name,profileUrl,password,onResult)
                onResult(true,null)
            }catch (e: Error){
                onResult(false,e.localizedMessage ?: "something went wrong")
            }
        }
    }
    fun signOut(){
        authRepository.signOut()
    }
}