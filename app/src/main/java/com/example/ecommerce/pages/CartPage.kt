package com.example.ecommerce.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.ecommerce.viewmodel.CartViewModel
import com.example.ecommerce.viewmodel.ThemeViewModel
import kotlin.math.round

@Composable
fun CartPage(modifier: Modifier = Modifier,cartViewModel: CartViewModel,themeViewModel: ThemeViewModel) {
    val totalPrice = round(cartViewModel.cartItems.sumOf { it.price.toDouble() } * 100) /100

    Column(
        modifier = Modifier
            .background(if(themeViewModel.bgToggle) Color(0xFF121212) else Color.White)
    ) {
        Text(
            modifier = Modifier
                .padding(30.dp)
                .fillMaxWidth(),
            text = "Total Price : $totalPrice $",
            textAlign = TextAlign.Center,
            fontSize = 26.sp
        )
        LazyColumn(
            modifier = Modifier
                .fillMaxSize(),
        ) {

            items(cartViewModel.cartItems.toList()) { cartItem ->
                Row(
                    modifier = Modifier
                        .padding(20.dp)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    AsyncImage(
                        model = cartItem.image,
                        contentDescription = cartItem.description
                    )
                    Column(
//                   modifier = Modifier
//                       .fillMaxWidth()
                    ) {

                        Text(
                            text = cartItem.price.toString() + " $",
                            fontSize = 26.sp
                        )
                        Button(
                            onClick = {
                                cartViewModel.removeFromCart(cartItem)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                        ) {
                            Text(
                                text = "Remove"
                            )
                        }
                    }
                }
            }
        }
    }
}


