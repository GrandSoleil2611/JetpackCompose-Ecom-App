package com.example.easyshop.screen

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import com.example.easyshop.page.CartPage
import com.example.easyshop.page.FavoritePage
import com.example.easyshop.page.HomePage
import com.example.easyshop.page.ProfilePage

@Composable
fun HomeScreen(modifier: Modifier = Modifier, navController: NavController) {
    val navItems = listOf(
        NavItem("Home", Icons.Default.Home),
        NavItem("Favorite", Icons.Default.Favorite),
        NavItem("Cart", Icons.Default.ShoppingCart),
        NavItem("Profile", Icons.Default.Person)
    )
    var selectedItem by remember {
        mutableStateOf(0)
    }
    Scaffold(bottomBar = {
        NavigationBar {
            navItems.forEachIndexed { index, navItem ->
                NavigationBarItem(
                    selected = index == selectedItem,
                    onClick = { selectedItem = index },
                    icon = {
                        Icon(imageVector = navItem.icon, contentDescription = navItem.label)
                    },
                    label = {
                        Text(text = navItem.label)
                    }
                )
            }
        }
    }) {
        ContentScreen(modifier = modifier.padding(it), selectedPage = selectedItem)
    }
}

@Composable
fun ContentScreen(modifier: Modifier = Modifier, selectedPage: Int) {
    when (selectedPage) {
        0 -> HomePage(modifier)
        1 -> FavoritePage(modifier)
        2 -> CartPage(modifier)
        3 -> ProfilePage(modifier)
    }
}

data class NavItem(val label: String, val icon: ImageVector)