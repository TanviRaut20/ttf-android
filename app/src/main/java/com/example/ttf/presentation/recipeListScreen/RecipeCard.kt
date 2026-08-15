package com.example.ttf.presentation.recipeListScreen

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ttf.R
import com.example.ttf.data.model.Recipe
import com.example.ttf.presentation.home.mealSection.MealType
import com.example.ttf.ui.theme.Dimens
import com.example.ttf.ui.theme.TTFTheme

@Composable
fun RecipeCard(
    recipe: Recipe,
    onClick: () -> Unit = {},
    onFavoriteClick: () -> Unit = {}
) {

    var isFavorite by rememberSaveable() {
        mutableStateOf(false)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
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

            RecipeContent(
                recipe = recipe,
                isFavorite = isFavorite,
                onFavoriteClick = {
                    isFavorite = !isFavorite
                }
            )
        }
    }

}

@Composable
fun RecipeContent(
    modifier: Modifier = Modifier,
    recipe: Recipe,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxHeight()
            .padding(
                start = 18.dp,
                top = 10.dp,
                end = 12.dp,
                bottom = 12.dp
            )
    ) {
        Text(
            text = recipe.title ?: "-",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(8.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            recipe.tags?.take(2)?.forEach { tag ->
                RecipeTags(tag)
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            RecipeInfo(
                icon = Icons.Default.Schedule,
                text = "${recipe.preparationTime} min"
            )

            Spacer(
                modifier = Modifier.width(16.dp)
            )

            RecipeInfo(
                icon = Icons.Default.LocalFireDepartment,
                text = "${recipe.calories} kcal",
                iconTint = MaterialTheme.colorScheme.primary
            )

            Spacer(
                modifier = Modifier.weight(1f)
            )

            FavoriteButton(
                isFavorite = isFavorite,
                onClick = onFavoriteClick
            )

        }
    }
}

@Composable
fun FavoriteButton(
    isFavorite: Boolean,
    onClick: () -> Unit
) {
    val scale by animateFloatAsState(
        targetValue = if (isFavorite) 1.25f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "favoriteScale"
    )

    val heartColor by animateColorAsState(
        targetValue = if (isFavorite){
            Color.Red
        } else{
            MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
        },
        animationSpec = tween (
            durationMillis = 200
        ),
        label = "favoriteColor"
    )

    IconButton(
        onClick = onClick
    ) {
        Icon(
            imageVector = if (isFavorite){
                Icons.Default.Favorite
            }else{
                Icons.Outlined.FavoriteBorder
            },
            contentDescription = if (isFavorite){
                "Remove from favorites"
            }else{
                "Add to favorites"
            },
            modifier = Modifier.size(24.dp)
                .scale(scale),
            tint = heartColor
        )
    }
}


@Composable
fun RecipeTags(
    tag: String
) {
    Box(
        modifier = Modifier
            .background(
                MaterialTheme.colorScheme.primary.copy(alpha = 0.08f),
                shape = RoundedCornerShape(50)
            )
            .padding(
                horizontal = 10.dp,
                vertical = 7.dp
            )
    ) {
        Text(
            text = tag,
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Medium
        )
    }
}


@Composable
fun RecipeInfo(
    icon: ImageVector,
    text: String,
    iconTint: Color = MaterialTheme.colorScheme.onSurface.copy(
        alpha = 0.55f
    )
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
            tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.55f)
        )

        Spacer(modifier = Modifier.width(6.dp))

        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.55f)
        )
    }
}


@Composable
fun RecipeImage(
    image: Int
) {
    Image(
        painter = painterResource(image),
        contentDescription = null,
        modifier = Modifier
            .width(120.dp)
            .fillMaxHeight(),
        contentScale = ContentScale.Crop
    )
}

@Preview(showBackground = true)
@Composable
fun RecipeCardPreview() {
    TTFTheme {
        RecipeCard(
            Recipe(
                1, "Greek Yogurt Protein Bowl",
                image = R.drawable.sample_greek_yogurt_protein_bowl,
                tags = listOf("High Protein", "Gluten Free", "Quick"),
                preparationTime = 10,
                calories = 380,
                mealType = MealType.BREAKFAST
            )
        )
    }
}