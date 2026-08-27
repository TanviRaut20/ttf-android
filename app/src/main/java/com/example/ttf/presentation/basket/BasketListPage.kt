package com.example.ttf.presentation.basket

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ttf.data.model.Recipe
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.tooling.preview.Preview
import com.example.ttf.data.model.sampleData.getRecipesForMeal
import com.example.ttf.presentation.home.mealSection.MealType
import com.example.ttf.ui.theme.TTFTheme

@Composable
fun BasketListPage(
    addedRecipes: List<Recipe>
){
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            horizontal = 16.dp,
            vertical = 16.dp
        ),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(
            items = addedRecipes,
            key = { recipe -> recipe.id}
        ){ addedRecipe ->
            BasketRecipeCard(
                recipe = addedRecipe
            )

        }
    }
}

@Preview(showBackground = true)
@Composable
fun BasketListPreview(){
    TTFTheme {
        BasketListPage(
            addedRecipes = getRecipesForMeal(MealType.BREAKFAST)
        )
    }
}