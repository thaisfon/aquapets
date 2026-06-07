package com.example.acuapets.ui.screens.registration

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.acuapets.ui.theme.DeepSeaBlue
import com.example.acuapets.ui.theme.OceanBlue
import com.example.acuapets.ui.theme.PureWhite

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SizeRecommendationScreen(
    isFreshWater: Boolean,
    goal: String,
    onAccept: (Int) -> Unit,
    onBack: () -> Unit
) {
    val recommendedLiters = when {
        !isFreshWater -> 100 // Marino suele requerir más
        goal.contains("grandes") -> 200
        goal.contains("disco") -> 250
        goal.contains("plantas") -> 60
        goal.contains("Gambario") -> 20
        else -> 60
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Recomendación", color = PureWhite) },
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
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Basado en tu objetivo:",
                    fontSize = 18.sp,
                    color = PureWhite.copy(alpha = 0.7f)
                )
                Text(
                    text = goal,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = PureWhite,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(vertical = 8.dp)
                )

                Spacer(modifier = Modifier.height(32.dp))

                Text(
                    text = "Te recomendamos un acuario de al menos",
                    fontSize = 16.sp,
                    color = PureWhite,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "$recommendedLiters Litros",
                    fontSize = 48.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.tertiary
                )

                Spacer(modifier = Modifier.height(48.dp))

                Button(
                    onClick = { onAccept(recommendedLiters) },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    Text("Aceptar y Continuar", fontSize = 18.sp)
                }
            }
        }
    }
}
