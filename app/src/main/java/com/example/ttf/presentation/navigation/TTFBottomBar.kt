package com.example.ttf.presentation.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ttf.ui.theme.TTFTheme

@Composable
fun TTFBottomBar(
    currentRoute: String?,
    onItemClick: (String) -> Unit
){

    val items = listOf(
        BottomNavItem.Recipes,
        BottomNavItem.Basket,
        BottomNavItem.Profile
    )

    Row(
        modifier = Modifier.fillMaxWidth()
            .height(80.dp)
            .background(Color.White)
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        items.forEach { item ->
            val isSelected = currentRoute == item.route

            BottomNavigationItem(
                item = item,
                isSelected = isSelected,
                onClick = {
                    onItemClick(item.route)
                }
            )
        }
    }
}


@Composable
private fun BottomNavigationItem(
    item: BottomNavItem,
    isSelected: Boolean,
    onClick: () -> Unit
){
    val orange = MaterialTheme.colorScheme.primary
    val gray = Color.Gray

    Column(
        modifier = Modifier.clickable{
            onClick()
        }
            .padding(horizontal = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier.height(36.dp)
                .then(
                    if (isSelected){
                        Modifier.clip(RoundedCornerShape(10.dp))
                            .background(orange)
                            .padding(horizontal = 16.dp)
                    }else{
                        Modifier
                    }
                ),
            contentAlignment = Alignment.Center
        ) {
            if (item == BottomNavItem.Basket){
                BadgedBox(
                    badge = {
                        Badge {
                            Text("1")
                        }
                    }
                ) {
                    Icon(
                        painter = painterResource(item.icon),
                        contentDescription = item.title,
                        tint = if (isSelected) Color.White else gray
                    )
                }
            } else {
                Icon(
                    painter = painterResource(item.icon),
                    contentDescription = item.title,
                    tint = if (isSelected) Color.White else gray
                )
            }
        }

        Text(
            text = item.title,
            color = if (isSelected) orange else gray,
            style = MaterialTheme.typography.labelSmall
        )
    }
}


@Preview(showBackground = true)
@Composable
fun BottomBarPreview(){
    TTFTheme {
        TTFBottomBar(
            currentRoute = BottomNavItem.Recipes.route,
            onItemClick = {

            }
        )
    }
}