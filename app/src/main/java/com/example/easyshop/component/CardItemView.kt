package com.example.easyshop.component

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun CartItemView(productId: String, quantity: Long) {
    Text(text = "Product: $productId ->>>>>>>>>>>>>$quantity")
}