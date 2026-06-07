package com.example.acuapets.ui.screens.registration

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.acuapets.ui.screens.HomeButton
import com.example.acuapets.ui.theme.DeepSeaBlue
import com.example.acuapets.ui.theme.OceanBlue
import com.example.acuapets.ui.theme.PureWhite
import com.example.acuapets.ui.theme.SkyBlue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GoalSelectionScreen(
    isFreshWater: Boolean,
    onGoalSelected: (String) -> Unit,
    onBack: () -> Unit
) {
    val goals = if (isFreshWater) {
        listOf(
            "Muchos peces pequeños (comunitario)",
            "Peces grandes",
            "Solo plantas (Aquascaping)",
            "Gambario",
            "Peces disco o Ciclídos"
        )
    } else {
        listOf(
            "Solo peces marinos",
            "Arrecife de coral",
            "Peces e invertebrados marinos",
            "Nano Reef"
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("¿Qué deseas?", color = PureWhite) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver", tint = PureWhite)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = OceanBlue)
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(OceanBlue, DeepSeaBlue)
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Cuéntanos tu objetivo",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = PureWhite,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                goals.forEachIndexed { index, goal ->
                    HomeButton(
                        text = goal,
                        onClick = { onGoalSelected(goal) },
                        containerColor = if (index % 2 == 0) MaterialTheme.colorScheme.primary else SkyBlue
                    )
                }
            }
        }
    }
}
