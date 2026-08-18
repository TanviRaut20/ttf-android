package com.example.ttf.data.model.sampleData

import com.example.ttf.R
import com.example.ttf.data.model.Recipe
import com.example.ttf.presentation.home.mealSection.MealType


fun getRecipesForMeal(mealType: MealType): List<Recipe>{
    return sampleRecipes.filter { recipe ->
        recipe.mealType == mealType
    }
}

fun getHeaderImage(mealType: MealType): Int{
    return when (mealType){
        MealType.BREAKFAST -> R.drawable.breakfast
        MealType.LUNCH -> R.drawable.lunch
        MealType.DINNER -> R.drawable.dinner
        MealType.SNACKS -> R.drawable.snacks
    }
}


val sampleRecipes = listOf(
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
    Recipe(
        2,
        "Egg Omlette",
        R.drawable.sample_omelette_breakfast,
        listOf("High Protein", "Quick"),
        15,
        200,
        MealType.BREAKFAST,
        yogurt_bowl_ingredients,
        sampleSteps,
        sampleProTip,
        sampleDescription,
        28
    ),
    Recipe(
        3,
        "Oats Chila",
        R.drawable.sample_oats_chila_breakfast,
        listOf("high Fibre", "Gut Friendly"),
        15,
        200,
        MealType.BREAKFAST,
        yogurt_bowl_ingredients,
        sampleSteps,
        sampleProTip,
        sampleDescription,
        28
    ),
    Recipe(
        4,
        "Egg Toast",
        R.drawable.sample_egg_toast_breakfast,
        listOf("High Protein", "Easy to make"),
        15,
        200,
        MealType.BREAKFAST,
        yogurt_bowl_ingredients,
        sampleSteps,
        sampleProTip,
        sampleDescription,
        28
    ),
    Recipe(
        5,
        "Chicken Shawarma Salad",
        R.drawable.sample_chicken_shawarma_salad_lunch,
        listOf("High Protein", "Quick"),
        50,
        480,
        MealType.LUNCH,
        yogurt_bowl_ingredients,
        sampleSteps,
        sampleProTip,
        sampleDescription,
        28
    ),
    Recipe(
        6,
        "Chickpea Salad Bowl",
        R.drawable.sample_chickpea_salad_lunch,
        listOf("High Fibre", "Easy"),
        30,
        460,
        MealType.LUNCH,
        yogurt_bowl_ingredients,
        sampleSteps,
        sampleProTip,
        sampleDescription,
        28
    ),
    Recipe(
        7,
        "Grilled Chicken Salad",
        R.drawable.sample_grilled_chicken_salad_lunch,
        listOf("High Protein", "Tasty"),
        45,
        500,
        MealType.LUNCH,
        yogurt_bowl_ingredients,
        sampleSteps,
        sampleProTip,
        sampleDescription,
        28
    ),
    Recipe(
        8,
        "Smokey Grilled Chicken",
        R.drawable.sample_smokey_grilled_chicken_dinner,
        listOf("High Protein", "Easy to make"),
        30,
        340,
        MealType.DINNER,
        yogurt_bowl_ingredients,
        sampleSteps,
        sampleProTip,
        sampleDescription,
        28
    ),
    Recipe(
        9,
        "Thai Chicken Lettuce Wrap",
        R.drawable.sample_thai_chicken_lettuce_wrap_dinner,
        listOf("High Dinner", "Tasty"),
        40,
        420,
        MealType.DINNER,
        yogurt_bowl_ingredients,
        sampleSteps,
        sampleProTip,
        sampleDescription,
        28
    ),
    Recipe(
        10,
        "Grilled Chicken Salad",
        R.drawable.sample_grilled_chicken_salad_lunch,
        listOf("High Protein", "Tasty"),
        30,
        360,
        MealType.DINNER,
        yogurt_bowl_ingredients,
        sampleSteps,
        sampleProTip,
        sampleDescription,
        28
    ),
    Recipe(
        11,
        "Antioxidants Bowl",
        R.drawable.sample_antioxidants_snacks,
        listOf("Antioxidants", "Quick"),
        5,
        190,
        MealType.SNACKS,
        yogurt_bowl_ingredients,
        sampleSteps,
        sampleProTip,
        sampleDescription,
        28
    ),
    Recipe(
        12,
        "Fruit Salad",
        R.drawable.sample_fruit_salad_snacks,
        listOf("Vitamins", "Quick Energy"),
        15,
        200,
        MealType.SNACKS,
        yogurt_bowl_ingredients,
        sampleSteps,
        sampleProTip,
        sampleDescription,
        28
    ),
    Recipe(
        13,
        "Frozen Peanut Butter Dates",
        R.drawable.sample_peanut_butter_dates_snacks,
        listOf("High Protein", "Quick Energy"),
        15,
        100,
        MealType.SNACKS,
        yogurt_bowl_ingredients,
        sampleSteps,
        sampleProTip,
        sampleDescription,
        28
    ),
    Recipe(
        14,
        "Peanut Butter Rice Cake",
        R.drawable.sample_rice_cake_snacks,
        listOf("Low Calories", "Quick Energy"),
        10,
        130,
        MealType.SNACKS,
        yogurt_bowl_ingredients,
        sampleSteps,
        sampleProTip,
        sampleDescription,
        28
    ),
)