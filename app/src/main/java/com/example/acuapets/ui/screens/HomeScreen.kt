package com.example.acuapets.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.acuapets.ui.theme.DeepSeaBlue
import com.example.acuapets.ui.theme.OceanBlue
import com.example.acuapets.ui.theme.PureWhite

@Composable
fun HomeScreen(
    onNavigateToOption1: () -> Unit,
    onNavigateToOption2: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(OceanBlue, DeepSeaBlue)
                )
            )
    ) {
        // Aquí iría el fondo de burbujas en el futuro
        
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "ACUAPETS",
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold,
                color = PureWhite,
                modifier = Modifier.padding(bottom = 48.dp)
            )

            HomeButton(
                text = "Introducir acuario existente",
                onClick = onNavigateToOption1
            )

            Spacer(modifier = Modifier.height(16.dp))

            HomeButton(
                text = "Empezar de 0 mi acuario",
                onClick = onNavigateToOption2,
                containerColor = Color(0xFF24A19C) // SkyBlue
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Text(
                text = "Mis Acuarios",
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium,
                color = PureWhite,
                modifier = Modifier.align(Alignment.Start)
            )
            
            // Placeholder para lista de acuarios
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .padding(top = 8.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = PureWhite.copy(alpha = 0.1f))
            ) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                    Text("Aún no tienes acuarios", color = PureWhite.copy(alpha = 0.6f))
                }
            }
        }
    }
}

@Composable
fun HomeButton(
    text: String,
    onClick: () -> Unit,
    containerColor: Color = MaterialTheme.colorScheme.primary
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = containerColor)
    ) {
        Text(
            text = text,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}
