package com.example.ecommerce.repositories

import com.example.ecommerce.model.UserModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import javax.inject.Inject

class AuthRepository @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
){
    val currentUser = auth.currentUser
    fun signUp(email: String, name:String,profileUrl:String = "", password: String, onResult:(Boolean, String?) -> Unit){
        auth.createUserWithEmailAndPassword(email,password)
            .addOnCompleteListener {
                if(it.isSuccessful){
                    val uniqueId = it.result.user?.uid
                    val user = UserModel(email,name,uniqueId!!,profileUrl)
                    firestore.collection("users").document(uniqueId)
                        .set(user)
                        .addOnCompleteListener {
                            if(it.isSuccessful)
                                onResult(true,null)
                            else{
                                onResult(false,"something went wrong")
                            }
                        }
                }
                else {
                    onResult(false,it.exception?.localizedMessage)
                }
            }
    }
    fun logIn(email: String,password: String,onResult: (Boolean, String?) -> Unit){
        auth.signInWithEmailAndPassword(email,password)
            .addOnCompleteListener {
                if(it.isSuccessful){
                    onResult(true,null)
                }
                else {
                    onResult(false,it.exception?.localizedMessage ?: "something went wrong")
                }
            }
    }
    fun signOut(){
        auth.signOut()
    }
}