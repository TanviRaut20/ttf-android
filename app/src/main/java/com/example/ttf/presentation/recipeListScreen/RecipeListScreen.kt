package com.example.ttf.presentation.recipeListScreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ttf.R
import com.example.ttf.data.model.Recipe
import com.example.ttf.data.model.sampleData.getRecipesForMeal
import com.example.ttf.presentation.home.mealSection.MealType
import com.example.ttf.ui.theme.TTFTheme

@Composable
fun RecipeListScreen(
    mealType: MealType,
    recipes: List<Recipe>,
    headerImage: Int,
    onBackClick: () -> Unit,
    onRecipeClick: (Recipe) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        RecipeHeader(
            mealType = mealType,
            recipeCount = recipes.size,
            headerImage = headerImage,
            onBackClick = onBackClick
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                horizontal = 16.dp,
                vertical = 16.dp
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(
                items = recipes,
                key = { recipe -> recipe.id}
            ){ recipe ->
                RecipeCard(
                    recipe = recipe,
                    onClick ={
                        onRecipeClick(recipe)
                    }
                )

            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun RecipeListPreview() {
    TTFTheme {
        RecipeListScreen(
            MealType.BREAKFAST,
            recipes = getRecipesForMeal(MealType.BREAKFAST),
            headerImage = R.drawable.breakfast
            , onBackClick = {  },
        onRecipeClick = { recipe -> }
        )
    }
}