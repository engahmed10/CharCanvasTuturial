package com.example.charcanvastuturial

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp

@Composable
fun BarChartScreen() {
    var currentDataset by remember { mutableStateOf("A") }
    Column(modifier = Modifier.padding(bottom = 200.dp).fillMaxSize()
    , verticalArrangement = Arrangement.Center) {
        // Buttons to switch between datasets
        Row {
            listOf("A", "B", "C").onEach  { datasetName ->
                Button(
                    onClick = { currentDataset = datasetName },
                    modifier = Modifier.padding(4.dp)
                ) {
                    Text("Dataset $datasetName")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        // Dynamic chart based on selected dataset
        Text("Current Chart: $currentDataset")
        Spacer(modifier = Modifier.height(8.dp))

        BarChart(
            data = when (currentDataset) {
                "A" -> listOf(
                    BarData(50f, Color.Red),
                    BarData(80f, Color.Green),
                    BarData(30f, Color.Blue),
                    BarData(100f, Color.Yellow)
                )
                "B" -> listOf(
                    BarData(75f, Color.Cyan),
                    BarData(45f, Color.Magenta),
                    BarData(90f, Color.Gray)
                )
                "C" -> listOf(
                    BarData(60f, Color.DarkGray),
                    BarData(120f, Color.LightGray),
                    BarData(30f, Color.Black),
                    BarData(80f, Color.Red),
                    BarData(100f, Color.Green)
                )
                else -> emptyList()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            barSpacing = 8f
        )
    }
}
@Composable
fun BarChart(
    data: List<BarData>,
    modifier: Modifier = Modifier,
    barSpacing: Float = 10f
) {

    Canvas(modifier = modifier.fillMaxSize()
        .offset(5.dp,50.dp)
    ) {
        val canvasWidth = size.width
        val canvasHeight = size.height

        val maxValue = data.maxOf { it.value }
        val barWidth = (canvasWidth - (data.size - 1) * barSpacing) / data.size
        data.forEachIndexed { index, barData ->
            val barHeight = (barData.value / maxValue) * canvasHeight
            val left = index * (barWidth + barSpacing)
            val top = canvasHeight - barHeight
            val originalColor = barData.color
            drawRect(
                color = Color(originalColor.toArgb().div(12)),
                topLeft = Offset(left+60f, top-120),
                size = Size(barWidth-40f, barHeight+120)
            )
            drawRect(
                color = originalColor,
                topLeft = Offset(left+40f, top),
                size = Size(barWidth-60f, barHeight),
            )
            drawLine(
                color = Color.Black,
                start = Offset(0f, size.height),
                end = Offset(size.width, size.height),
                strokeWidth = 1.dp.toPx()
            )
            // draw Y-Axis
            drawLine(
                color = Color.Black,
                start = Offset(0f, 0f),
                end = Offset(0f, size.height),
                strokeWidth = 1.dp.toPx()
            )
        }
    }
}

data class BarData(val value: Float, val color: Color)

