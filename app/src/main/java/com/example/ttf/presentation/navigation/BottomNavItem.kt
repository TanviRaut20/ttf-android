package com.example.ttf.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ShoppingBasket
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.ttf.R


sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: Int
){
    data object Recipes: BottomNavItem(
        route = "home",
        title = "Recipes",
        icon = R.drawable.home
    )

    data object Basket: BottomNavItem(
        route = "basket",
        title = "Basket",
        icon = R.drawable.basket
    )

    data object Profile: BottomNavItem(
        route = "profile",
        title = "Profile",
        icon = R.drawable.profile
    )

}