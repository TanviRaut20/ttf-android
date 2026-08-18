package com.example.ttf.presentation.recipeDetailPage

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ttf.R
import com.example.ttf.ui.theme.Dimens
import com.example.ttf.ui.theme.TTFTheme

@Composable
fun RecipeTabs(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            //Ingredients
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable {
                        onTabSelected(0)
                    },
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.ingredients),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (selectedTab == 0){
                        MaterialTheme.colorScheme.primary
                    }else{
                        Color.Gray
                    }
                )

                Spacer(modifier = Modifier.height(16.dp))

                Box(
                    modifier = Modifier.fillMaxWidth()
                        .height(2.dp)
                        .background(
                            if (selectedTab == 0){
                                MaterialTheme.colorScheme.primary
                            }else{
                                Color.Transparent
                            }
                        )
                )
            }


            //Steps
            Column(
                modifier = Modifier.weight(1f)
                    .clickable{ onTabSelected(1) },
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.steps),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (selectedTab == 1){
                        MaterialTheme.colorScheme.primary
                    }else{
                        Color.Gray
                    }
                )

                Spacer(modifier = Modifier.height(16.dp))

                Box(
                    modifier = Modifier.fillMaxWidth()
                        .height(2.dp)
                        .background(
                            if (selectedTab == 1){
                                MaterialTheme.colorScheme.primary
                            }else{
                                Color.Gray
                            }
                        )
                )
            }
        }

        Box(
            modifier = Modifier.fillMaxWidth()
                .height(1.dp)
                .background(Color.LightGray)
        )
    }
}


@Preview(showBackground = true)
@Composable
fun RecipeTabsPreview(){
    TTFTheme {
        RecipeTabs(
            selectedTab = 0,
            onTabSelected = {},
            modifier = Modifier
        )
    }
}