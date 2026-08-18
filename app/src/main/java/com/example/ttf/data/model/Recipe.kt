package com.example.ttf.data.model

import com.example.ttf.presentation.home.mealSection.MealType

class Recipe(
    val id: Int,
    val title: String?,
    val image: Int,
    val tags: List<String>?,
    val preparationTime: Int?,
    val calories: Int?,
    val mealType: MealType,
    val ingredients: List<Ingredient>,
    val steps: List<Steps>,
    val proTip: String,
    val description: String,
    val protein: Int,
)