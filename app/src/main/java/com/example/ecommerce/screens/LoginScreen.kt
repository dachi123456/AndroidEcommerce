package com.example.ecommerce.screens


import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.ecommerce.R
import com.example.ecommerce.viewmodel.AuthViewModel
import dagger.hilt.android.lifecycle.HiltViewModel


@Composable
fun LoginScreen(navController: NavController,authViewModel: AuthViewModel = hiltViewModel()){

    var email by remember {
        mutableStateOf("")
    }
    var password by remember {
        mutableStateOf("")
    }
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.authpic),
            contentDescription = "auth picture",

            )
        Spacer(
            modifier = Modifier
                .height(20.dp)
        )


        OutlinedTextField(
            onValueChange = {
                email = it
            },
            value = email,
            label = {
                Text("Your Email")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
        )
        Spacer(
            modifier = Modifier
                .height(10.dp)
        )
        OutlinedTextField(
            onValueChange = {
                password = it
            },
            value = password,
            label = {
                Text("password")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
        )
        Spacer(
            modifier = Modifier
                .height(40.dp)
        )
        Button(
            onClick = {
                authViewModel.logIn(email,password){success,error ->
                    if(success){
                        Toast.makeText(context, "login was successful", Toast.LENGTH_LONG).show()
                        navController.navigate("main"){
                            popUpTo(0){
                                inclusive = true
                            }
                        }
                    }else {
                        Toast.makeText(context,error, Toast.LENGTH_LONG).show()
                    }

                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text(
                text = "Login",
                fontSize = 20.sp
            )
        }
        Spacer(
            modifier = Modifier
                .height(20.dp)
        )
        OutlinedButton (
            onClick = {
                navController.navigate("auth")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
            ) {
            Text(
                text = "Sign Up",
                fontSize = 20.sp
            )
        }
    }
}