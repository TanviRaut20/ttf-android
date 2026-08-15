package com.example.ttf.presentation.recipeListScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ttf.presentation.home.mealSection.MealType
import com.example.ttf.ui.theme.Dimens
import com.example.ttf.ui.theme.TTFTheme

@Composable
fun RecipeHeader(
    mealType: MealType,
    recipeCount: Int,
    headerImage: Int,
    onBackClick: () -> Unit,
//    onRecipeClick: (Recipe) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
    ) {
        Image(
            painter = painterResource(headerImage),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )


        IconButton(
            onClick = onBackClick,
            modifier = Modifier
                .padding(Dimens.PaddingMedium)
                .size(60.dp)
                .background(
                    color = MaterialTheme.colorScheme.surface,
                    shape = CircleShape
                )
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back"
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 36.dp, bottom = 32.dp)
        ) {
            Text(
                text = "$recipeCount recipes",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White
            )

            Text(
                text = mealType.displayName,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }

}


@Preview(showBackground = true)
@Composable
fun RecipeHeaderPreview() {
    TTFTheme {
        RecipeHeader(
            MealType.BREAKFAST,
            3,
            headerImage = com.example.ttf.R.drawable.breakfast
        ) { }
    }
}