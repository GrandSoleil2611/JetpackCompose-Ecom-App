package com.example.easyshop.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.easyshop.GlobalNavController
import com.example.easyshop.model.CategoryModel
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

@Composable
fun CategoriesView() {
    val categoryList = remember { mutableStateOf<List<CategoryModel>>(emptyList()) }

    LaunchedEffect(Unit) {
        Firebase.firestore.collection("data").document("stock").collection("categories").get()
            .addOnCompleteListener {
                if (it.isSuccessful) {
                    val resultList =
                        it.result.documents.mapNotNull { doc -> doc.toObject(CategoryModel::class.java) }
                    categoryList.value = resultList
                }
            }
    }
    LazyRow(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
        items(categoryList.value) {
            CategoryItem(categoryModel = it)
        }
    }
}

@Composable
fun CategoryItem(categoryModel: CategoryModel) {
    Card(
        modifier = Modifier
            .size(90.dp)
            .clickable { GlobalNavController.navController.navigate("category-page/${categoryModel.id}") },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(contentColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()
        ) {
            AsyncImage(
                model = categoryModel.url,
                contentDescription = categoryModel.name,
                modifier = Modifier.size(50.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(text = categoryModel.name, color = MaterialTheme.colorScheme.onSurface)
        }
    }
}