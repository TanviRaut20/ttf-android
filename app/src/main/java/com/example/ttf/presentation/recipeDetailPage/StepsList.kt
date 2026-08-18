package com.example.ttf.presentation.recipeDetailPage

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ttf.data.model.Steps
import com.example.ttf.data.model.sampleData.sampleSteps
import com.example.ttf.ui.theme.TTFTheme

@Composable
fun StepsList(
    steps: List<Steps>,
    modifier: Modifier = Modifier
){
    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        steps.forEachIndexed { index, step ->

            StepRow(
                steps = step,
                stepNumber = index + 1
            )
        }
    }
}


@Composable
fun StepRow(
    steps: Steps,
    stepNumber: Int
){
    Row(
        modifier = Modifier.fillMaxWidth()
            .padding(vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(44.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.Center
        ){
            Text(
                text = stepNumber.toString(),
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.width(20.dp))

        Text(
            text = steps.step,
            modifier = Modifier.weight(1f)
        )
    }
}



@Preview(showBackground = true)
@Composable
fun StepsListPreview(){
    TTFTheme {
        StepsList(
            sampleSteps
        )
    }
}