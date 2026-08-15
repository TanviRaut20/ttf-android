package com.example.ttf.presentation.home

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.example.ttf.R
import com.example.ttf.data.model.FitnessTip
import com.example.ttf.presentation.home.mealSection.MealSection
import com.example.ttf.presentation.home.mealSection.MealType
import com.example.ttf.presentation.navigation.TTFBottomBar
import com.example.ttf.ui.theme.Dimens
import com.example.ttf.ui.theme.TTFTheme

@Composable
fun HomeScreen(
    onMealClick: (MealType) -> Unit
) {

    val fitnessTipsList = listOf(
        FitnessTip(
            title = "Protein Time",
            description = "Consume 20–40g protein within 30 mins post-workout for optimal muscle protein synthesis.",
            icon = R.drawable.flexed_biceps_medium_light_skin_tone
        ),

        FitnessTip(
            title = "Stay Hydrated",
            description = "Even 2% dehydration reduces strength output by up to 10%. Drink 500ml before lifting.",
            icon = R.drawable.droplet
        ),

        FitnessTip(
            title = "Get Enough Sleep",
            description = "Growth hormone peaks during deep sleep. 7–9 hours is non-negotiable for muscle building.",
            icon = R.drawable.sleeping_face
        )

    )



    Scaffold(

        bottomBar = {
            TTFBottomBar()
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            item {
                HomeTopBar()
            }

            item {
                NutritionCard()
            }

            item {
                Text(
                    modifier = Modifier.padding(Dimens.PaddingMedium),
                    text = stringResource(R.string.what_are_you_eating),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
            }

            item {
                MealSection(
                    onMealClick = onMealClick
                )
                Spacer(modifier = Modifier.height(Dimens.PaddingSmall))
            }

            item {
                Text(
                    modifier = Modifier.padding(Dimens.PaddingMedium),
                    text = stringResource(R.string.fitness_tips),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
            }

            items(fitnessTipsList){ tip ->
                FitnessTipCard(
                    title = tip.title ?: "-",
                    description = tip.description ?: "-",
                    icon = tip.icon
                )

                Spacer(modifier = Modifier.height(Dimens.PaddingMedium))
            }
        }

    }
}


@Preview(showBackground = true)
@Composable
fun HomeScreenPreview(){
    TTFTheme {
        HomeScreen(
            onMealClick = {

            }
        )
    }
}