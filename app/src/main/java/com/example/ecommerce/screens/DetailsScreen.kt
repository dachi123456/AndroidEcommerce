package com.example.ecommerce.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.ecommerce.model.ProductModel
import com.example.ecommerce.viewmodel.CartViewModel
import com.example.ecommerce.viewmodel.ThemeViewModel


@Composable
fun DetailsScreen(
    product: ProductModel?,
    navController: NavController,
    cartViewModel: CartViewModel,
    themeViewModel: ThemeViewModel
) {
    Column(
        modifier = Modifier
            .background( color = if(themeViewModel.bgToggle) themeViewModel.DarkBg else Color.White)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,

    ) {

        product?.let { item ->
            Text(
                text = item.title,
                textAlign = TextAlign.Center,
                fontSize = 26.sp,
                modifier = Modifier.fillMaxWidth(),
                color = if(themeViewModel.bgToggle) themeViewModel.TextPrimary else Color.DarkGray
            )

            AsyncImage(
                model = item.image,
                contentDescription = item.title,
                modifier = Modifier.padding(30.dp)
            )

            Text(
                text = "${item.price} $",
                textAlign = TextAlign.Center,
                fontSize = 26.sp,
                modifier = Modifier.fillMaxWidth(),
                color = if(themeViewModel.bgToggle) themeViewModel.TextPrimary else Color.DarkGray,

            )

            Row(
                modifier = Modifier
                    .padding(30.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Button(onClick = { navController.navigate("main") }) {
                    Text("Go Back")
                }

                Button(onClick = {
                    cartViewModel.addToCart(item)
                }) {
                    Text("Add To Cart")
                }
            }
        }
    }
}
