package com.example.ttf.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ttf.data.model.sampleData.getHeaderImage
import com.example.ttf.data.model.sampleData.getRecipesForMeal
import com.example.ttf.data.model.sampleData.sampleRecipes
import com.example.ttf.presentation.home.HomeScreen
import com.example.ttf.presentation.home.mealSection.MealType
import com.example.ttf.presentation.profile.ProfileScreen
import com.example.ttf.presentation.recipeDetailPage.RecipeDetailPage
import com.example.ttf.presentation.recipeListScreen.RecipeListScreen

@Composable
fun AppNavigation(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ){
        composable("home"){
            HomeScreen(
                onMealClick = { mealType ->
                    navController.navigate("recipes/${mealType}")
                }
            )
        }

        composable(
            "recipes/{mealType}"
        ) { backStackEntry ->

            val mealType = backStackEntry.arguments?.getString("mealType")?.let { MealType.valueOf(it) }

            if (mealType != null){
                RecipeListScreen(
                    mealType = mealType,
                    recipes = getRecipesForMeal(mealType),
                    headerImage = getHeaderImage(mealType),
                    onBackClick = {
                        navController.popBackStack()
                    },
                    onRecipeClick = { recipe ->
                        navController.navigate("recipeDetail/${recipe.id}")
                    }
                )
            }

        }

        composable(
            "recipeDetail/{recipeId}"
        ){ backStackEntry ->
            val recipeId = backStackEntry
                .arguments
                ?.getString("recipeId")
                ?.toIntOrNull()

            val recipe = sampleRecipes.find { recipe ->
                recipe.id == recipeId
            }

            if (recipe != null){
                RecipeDetailPage(
                    recipe = recipe,
                    onBackClick = {
                        navController.popBackStack()
                    },
                    onFavoriteClick = {

                    },
                    onShareClick = {

                    },
                    onSaveToBasket = {

                    }
                )
            }
        }

        composable("profile"){
            ProfileScreen()
        }
    }

}