package com.example.ttf.presentation.home.mealSection

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.unit.dp
import com.example.ttf.R
import com.example.ttf.data.model.Meal
import com.example.ttf.ui.theme.Dimens

@Composable
fun MealSection(
    onMealClick:(MealType) -> Unit
) {

    val meals = listOf(

        Meal(
            type = MealType.BREAKFAST,
            title = "Breakfast",
            subtitle = "🌅Fuel your morning right",
            image = R.drawable.breakfast
        ),

        Meal(
            type = MealType.LUNCH,
            title = "Lunch",
            subtitle = "🥗Power through your afternoon",
            image = R.drawable.lunch
        ),

        Meal(
            type = MealType.DINNER,
            title = "Dinner",
            subtitle = "🍽️Recover and rebuild overnight",
            image = R.drawable.dinner
        ),

        Meal(
            type = MealType.SNACKS,
            title = "Snacks",
            subtitle = "⚡Smart fuel between meals",
            image = R.drawable.snacks
        )
    )

    Column(
        modifier = Modifier.padding(start = Dimens.PaddingSmall, end = Dimens.PaddingSmall),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = Dimens.PaddingSmall, end = Dimens.PaddingSmall),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            MealCard(
                meal = meals[0],
                modifier = Modifier.weight(1f),
                onClick = {
                    onMealClick(meals[0].type)
                }
            )

            MealCard(
                meal = meals[1],
                modifier = Modifier.weight(1f),
                onClick = {
                    onMealClick(meals[1].type)
                }
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = Dimens.PaddingSmall, end = Dimens.PaddingSmall),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            MealCard(
                meal = meals[2],
                modifier = Modifier.weight(1f),
                onClick = {
                    onMealClick(meals[2].type)
                }
            )

            MealCard(
                meal = meals[3],
                modifier = Modifier.weight(1f),
                onClick = {
                    onMealClick(meals[3].type)
                }
            )
        }
    }


}