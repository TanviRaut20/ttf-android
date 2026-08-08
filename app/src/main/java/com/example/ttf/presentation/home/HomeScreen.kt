package com.example.ttf.presentation.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.ttf.presentation.home.mealSection.MealSection
import com.example.ttf.presentation.navigation.TTFBottomBar

@Composable
fun HomeScreen() {
    Scaffold(
        bottomBar = {
            TTFBottomBar()
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            item {
                HomeTopBar()
            }

            item {
                NutritionCard()
            }

            item {
                MealSection()
            }

            item {
                FitnessTipCard()
            }
        }

    }
}