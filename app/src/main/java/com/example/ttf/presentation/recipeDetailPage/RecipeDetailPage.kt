package com.example.ttf.presentation.recipeDetailPage

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccessTime
import androidx.compose.material.icons.outlined.FitnessCenter
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ttf.R
import com.example.ttf.data.model.Recipe
import com.example.ttf.data.model.sampleData.sampleDescription
import com.example.ttf.data.model.sampleData.sampleProTip
import com.example.ttf.data.model.sampleData.sampleSteps
import com.example.ttf.data.model.sampleData.yogurt_bowl_ingredients
import com.example.ttf.presentation.home.mealSection.MealType
import com.example.ttf.presentation.recipeListScreen.RecipeTags
import com.example.ttf.ui.theme.TTFTheme

@Composable
fun RecipeDetailPage(
    recipe: Recipe,
    onBackClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    onShareClick: () -> Unit,
    onSaveToBasket: () -> Unit
){
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        var selectedTab by remember {
            mutableStateOf(1)
        }

        var isFavourite by remember {
            mutableStateOf(false)
        }

        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            LazyColumn(
                modifier = Modifier.weight(1f)
                    .fillMaxWidth()
            ) {
                //header
                item {
                    RecipeDetailHeader(
                        headerImage = recipe.image,
                        isFavourite = isFavourite,
                        onFavoriteClick = {
                            isFavourite = !isFavourite
                            onFavoriteClick()
                        },
                        onShareClick = onShareClick,
                        onBackClick = onBackClick
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = recipe.title ?: "-",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(start = 24.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    //tags
                    Row(
                        modifier = Modifier.fillMaxWidth()
                            .padding(start = 24.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        recipe.tags?.forEach { tag->
                            RecipeTags(
                                tag = tag
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    //Stat cards
                    Row(
                        modifier = Modifier.fillMaxWidth()
                            .padding(start = 24.dp, end = 24.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                    ) {
                        RecipeStatsCard(
                            icon = Icons.Outlined.AccessTime,
                            stats = "${recipe.preparationTime} min",
                            subtitle = "Time",
                            modifier = Modifier.weight(1f)
                        )
                        RecipeStatsCard(
                            icon = Icons.Outlined.LocalFireDepartment,
                            stats = "${recipe.calories} kcal",
                            subtitle = "Calories",
                            modifier = Modifier.weight(1f)
                        )
                        RecipeStatsCard(
                            icon = Icons.Outlined.FitnessCenter,
                            stats = "${recipe.protein} g",
                            subtitle = "Protein",
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    //Description
                    Text(
                        text = recipe.description,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface.copy(0.6f),
                        modifier = Modifier.padding(start = 24.dp, end = 24.dp)
                    )

                    Spacer(modifier = Modifier.height(28.dp))

                    //Ingredients / Steps tabs
                    RecipeTabs(
                        selectedTab = selectedTab,
                        onTabSelected = {
                            selectedTab = it
                        },
                        modifier = Modifier.padding(start = 24.dp, end = 24.dp)
                    )

                    //Tab content
                    if (selectedTab == 0){
                        IngredientList(
                            ingredients = recipe.ingredients,
                            modifier = Modifier.padding(start = 24.dp, end = 24.dp)
                        )
                    } else {
                        StepsList(
                            steps = recipe.steps,
                            modifier = Modifier.padding(start = 24.dp, end = 24.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    //Pro Tip
                    ProTipCard(
                        recipe.proTip,
                        modifier = Modifier.padding(start = 24.dp, end = 24.dp)
                    )

                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
            
            //Fixed bottom button
            SaveToBasket(
                onClick = onSaveToBasket,
                modifier = Modifier.padding(start = 24.dp, end = 24.dp, bottom = 24.dp)
            )
        }

    }
}


@Preview(showBackground = true)
@Composable
fun RecipeDetailPagePreview(){
    TTFTheme {
        RecipeDetailPage(
            Recipe(
                1,
                "Yogurt Bowl",
                R.drawable.sample_greek_yogurt_protein_bowl,
                listOf("high protein", "low calories"),
                30,
                250,
                MealType.BREAKFAST,
                yogurt_bowl_ingredients,
                sampleSteps,
                sampleProTip,
                sampleDescription,
                28
            ),
            onBackClick = {},
            onFavoriteClick = {},
            onShareClick = {},
            onSaveToBasket = {}
        )
    }
}