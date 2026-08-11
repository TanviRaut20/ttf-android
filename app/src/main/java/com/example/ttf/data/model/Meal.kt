package com.example.ttf.data.model

import com.example.ttf.presentation.home.mealSection.MealType

data class Meal(
    val type: MealType?,
    val title: String?,
    val subtitle: String?,
    val image: Int
)