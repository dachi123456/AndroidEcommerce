package com.example.ecommerce.pages

import android.widget.Spinner
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.loader.content.Loader
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.ecommerce.viewmodel.CartViewModel
import com.example.ecommerce.viewmodel.ProductViewModel
import com.example.ecommerce.viewmodel.ThemeViewModel

@Composable
fun HomePage(
    productViewModel: ProductViewModel = viewModel(),
    navController: NavController,
    cartViewModel: CartViewModel,
    themeViewModel: ThemeViewModel
){
    LaunchedEffect(Unit) {
        productViewModel.loadProducts()
    }
    val products = productViewModel.products
    val loading = productViewModel.isLoading
    val error = productViewModel.errorMessage

    LazyColumn(
        modifier = Modifier
            .background(if(themeViewModel.bgToggle) themeViewModel.DarkBg else Color.White)
            .fillMaxWidth()
    ) {
       items(products){
           if (loading){
               Column (
                   modifier = Modifier
                       .fillMaxSize(),
                   horizontalAlignment = Alignment.CenterHorizontally,
                   verticalArrangement = Arrangement.Center
               ){
                   CircularProgressIndicator()
               }
           }
           Column (
               verticalArrangement = Arrangement.Center,
               horizontalAlignment = Alignment.CenterHorizontally,
               modifier = Modifier
                   .padding(30.dp)
                   .fillMaxWidth()
           ) {
               Text(
                   text = it.title,
                   color = if(themeViewModel.bgToggle) themeViewModel.TextPrimary else Color.DarkGray
               )
               AsyncImage(
                   contentDescription = it.title,
                   model = it.image,
                   modifier = Modifier
                       .fillMaxWidth()
                       .height(200.dp)
               )
               Row(
                   modifier = Modifier
                       .fillMaxWidth()
                       .padding(30.dp),
                   horizontalArrangement = Arrangement.SpaceAround
               ) {
                   Button(
                       onClick = {
                           navController.navigate("details/${it.id}")
                       }

                   ) {
                       Text(
                           text = "Details"
                       )
                   }
                   Button(
                       onClick = {
                           cartViewModel.addToCart(it)
                       },
                       colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray)
                   ) {
                       Text(
                           text = "Add to Cart"
                       )
                   }
               }
           }
       }

    }
}