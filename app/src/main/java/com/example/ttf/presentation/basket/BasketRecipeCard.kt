package com.example.ttf.presentation.basket

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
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
import com.example.ttf.presentation.recipeListScreen.RecipeImage
import com.example.ttf.ui.theme.Dimens
import com.example.ttf.ui.theme.TTFTheme

@Composable
fun BasketRecipeCard(
    recipe: Recipe
) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(Dimens.CardRadius),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {
        Row(
            modifier = Modifier.height(150.dp)
        ) {
            RecipeImage(
                image = recipe.image
            )

            BasketRecipeContent(
                recipe = recipe,
                onDeleteClick = {

                },
                onAddToCart = {

                }
            )

        }
    }
}

@Composable
fun BasketRecipeContent(
    modifier: Modifier = Modifier,
    recipe: Recipe,
    onDeleteClick: () -> Unit,
    onAddToCart: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxHeight()
            .padding(
                start = 18.dp,
                top = 10.dp,
                end = 12.dp,
                bottom = 12.dp
            )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(top = 8.dp),
            verticalAlignment = Alignment.Top
        ) {
            Text(
                text = recipe.title ?: "-",
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            DeleteButton(
                onClick = onDeleteClick
            )
        }

        Spacer(Modifier.height(8.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "${recipe.calories} kcal",
                style = MaterialTheme.typography.labelMedium,
                color = Color.Gray
            )
            Text(
                text = "|",
                style = MaterialTheme.typography.labelMedium,
                color = Color.Gray
            )
            Text(
                text = "${recipe.protein} g protein",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }

        Spacer(modifier = Modifier.weight(1f))
        Spacer(modifier = Modifier.height(10.dp))

        AddToCart(
            onClick = onAddToCart
        )

    }
}

@Composable
fun DeleteButton(
    onClick: () -> Unit
) {

    Box(
        modifier = Modifier
            .size(28.dp)
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ) {
                onClick()
            },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(R.drawable.trash_svgrepo_com),
            contentDescription = "Delete",
            modifier = Modifier.size(24.dp),
            tint = Color.Gray
        )
    }
}

@Composable
fun AddToCart(
    onClick: () -> Unit
){
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary
        )
    ) {
        Icon(
            painter = painterResource(R.drawable.shopping_cart),
            contentDescription = null,
            modifier = Modifier.size(18.dp),
            tint = Color.White
        )

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = stringResource(R.string.get_ingredients),
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
    }

}



@Preview(showBackground = true)
@Composable
fun BasketRecipeCardPreview() {
    TTFTheme {
        BasketRecipeCard(
            Recipe(
                1, "Greek Yogurt Protein Bowl",
                image = R.drawable.sample_greek_yogurt_protein_bowl,
                tags = listOf("High Protein", "Gluten Free", "Quick"),
                preparationTime = 10,
                calories = 380,
                mealType = MealType.BREAKFAST,
                yogurt_bowl_ingredients,
                sampleSteps,
                sampleProTip,
                sampleDescription,
                28
            )
        )
    }
}