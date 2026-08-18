package com.example.ttf.presentation.recipeDetailPage

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ttf.R
import com.example.ttf.ui.theme.Dimens
import com.example.ttf.ui.theme.TTFTheme

@Composable
fun RecipeDetailHeader(
    headerImage: Int,
    isFavourite: Boolean,
    onFavoriteClick: () -> Unit,
    onShareClick: () -> Unit,
    onBackClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp)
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

        IconButton(
            onClick = onFavoriteClick,
            modifier = if (isFavourite) {
                Modifier
                    .padding(
                        start = Dimens.PaddingMedium,
                        end = 90.dp,
                        top = Dimens.PaddingMedium
                    )
                    .size(60.dp)
                    .align(Alignment.TopEnd)
                    .background(
                        color = Color(0xFFC51538),
                        shape = CircleShape
                    )
            } else {
                Modifier
                    .padding(
                        start = Dimens.PaddingMedium,
                        end = 90.dp,
                        top = Dimens.PaddingMedium
                    )
                    .size(60.dp)
                    .align(Alignment.TopEnd)
                    .background(
                        color = MaterialTheme.colorScheme.surface,
                        shape = CircleShape
                    )
            }
        ) {
            if (isFavourite){
                Icon(
                    imageVector = Icons.Filled.Favorite,
                    contentDescription = "Favorite",
                    tint = Color.White
                )
            }else{
                Icon(
                    imageVector = Icons.Outlined.FavoriteBorder,
                    contentDescription = "Favorite",
                )
            }

        }

        IconButton(
            onClick = onShareClick,
            modifier = Modifier
                .padding(Dimens.PaddingMedium)
                .size(60.dp)
                .align(Alignment.TopEnd)
                .background(
                    color = MaterialTheme.colorScheme.surface,
                    shape = CircleShape
                )
        ) {
            Icon(
                imageVector = Icons.Outlined.Share,
                contentDescription = "Back"
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun RecipeDetailHeaderPreview() {
    TTFTheme {
        RecipeDetailHeader(
            headerImage = R.drawable.sample_greek_yogurt_protein_bowl,
            isFavourite = false,
            onFavoriteClick = {},
            onShareClick = {},
            onBackClick = {}
        )
    }
}