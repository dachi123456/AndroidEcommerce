package com.example.ecommerce.screens


import ProfilePage
import ProfileViewModel
import android.graphics.drawable.Icon
import android.media.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.ecommerce.pages.CartPage
import com.example.ecommerce.pages.HomePage
import com.example.ecommerce.viewmodel.AuthViewModel
import com.example.ecommerce.viewmodel.CartViewModel
import com.example.ecommerce.viewmodel.ProductViewModel
import com.example.ecommerce.viewmodel.ThemeViewModel


@Composable
fun MainScreen(navController: NavController,cartViewModel: CartViewModel,themeViewModel: ThemeViewModel,profileViewModel: ProfileViewModel){
    val listOfIcons = listOf<NavItem>(
        NavItem("Home",Icons.Default.Home),
        NavItem("Cart",Icons.Default.ShoppingCart),
        NavItem("Profile",Icons.Default.Person)
    )
    var selected by remember {
        mutableIntStateOf(0)
    }
    Scaffold(

        bottomBar = {

            NavigationBar(
                containerColor = if (themeViewModel.bgToggle) themeViewModel.darkBlue else Color.White
            ) {

                listOfIcons.forEachIndexed { index, navItem ->
                    NavigationBarItem(
                        selected = index == selected,
                        onClick = {
                            selected = index
                        },
                        icon = {
                            Icon(contentDescription = navItem.contentDesc, imageVector = navItem.icon)
                        },

                    )
                }
            }
        }
    ){
        Content(modifier = Modifier.padding(it), pageIndex = selected,navController = navController,cartViewModel = cartViewModel, themeViewModel = themeViewModel, profileViewModel = profileViewModel)
    }

}
@Composable
fun Content(
    modifier: Modifier = Modifier,
    pageIndex: Int,
    navController: NavController,
    cartViewModel: CartViewModel,
    themeViewModel: ThemeViewModel,
    profileViewModel: ProfileViewModel
) {
    when (pageIndex){
        0 -> HomePage(navController = navController, cartViewModel = cartViewModel, themeViewModel = themeViewModel)
        1 -> {
            CartPage(cartViewModel = cartViewModel, themeViewModel = themeViewModel)
        }
        2 -> ProfilePage(navController = navController, themeViewModel = themeViewModel, profileViewModel = profileViewModel)
    }
}

class NavItem(
   val contentDesc: String,
   val icon: ImageVector
)