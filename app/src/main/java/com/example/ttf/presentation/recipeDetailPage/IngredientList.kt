package com.example.ttf.presentation.recipeDetailPage

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ttf.data.model.Ingredient
import com.example.ttf.data.model.sampleData.yogurt_bowl_ingredients
import com.example.ttf.ui.theme.TTFTheme

@Composable
fun IngredientList(
    ingredients: List<Ingredient>,
    modifier: Modifier = Modifier
){
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        ingredients.forEach{ ingredient ->
            IngredientRow(
                ingredient = ingredient
            )

            HorizontalDivider(
                color = Color.Gray.copy(alpha = 0.5f)
            )
        }
    }
}


@Composable
fun IngredientRow(
    ingredient: Ingredient
){
    Row(
        modifier = Modifier.fillMaxWidth()
            .padding(vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = ingredient.name,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.bodyLarge
        )

        Text(
            text = ingredient.quantity,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
    }
}



@Preview(showBackground = true)
@Composable
fun IngredientListPreview(){
    TTFTheme {
        IngredientList(
            ingredients = yogurt_bowl_ingredients
        )
    }
}