package com.example.acuapets.ui.screens.registration

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.acuapets.ui.screens.HomeButton
import com.example.acuapets.ui.theme.DeepSeaBlue
import com.example.acuapets.ui.theme.OceanBlue
import com.example.acuapets.ui.theme.PureWhite
import com.example.acuapets.ui.theme.SkyBlue

@Composable
fun RegistrationStartScreen(
    onOptionEstablished: () -> Unit,
    onOptionIncomplete: () -> Unit,
    onBack: () -> Unit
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "¿Cuál es el estado de tu acuario?",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = PureWhite,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 48.dp)
            )

            HomeButton(
                text = "Ya lo tengo montado",
                onClick = onOptionEstablished
            )

            Spacer(modifier = Modifier.height(24.dp))

            HomeButton(
                text = "Está inacabado",
                onClick = onOptionIncomplete,
                containerColor = SkyBlue
            )

            Spacer(modifier = Modifier.height(48.dp))

            TextButton(onClick = onBack) {
                Text("Volver", color = PureWhite.copy(alpha = 0.7f))
            }
        }
    }
}
