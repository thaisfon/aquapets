package com.example.acuapets.ui.screens.registration

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.acuapets.ui.theme.DeepSeaBlue
import com.example.acuapets.ui.theme.OceanBlue
import com.example.acuapets.ui.theme.PureWhite

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TankDetailsScreen(
    onNext: (String, String) -> Unit,
    onBack: () -> Unit
) {
    var tankName by remember { mutableStateOf("") }
    var capacity by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Datos del Acuario", color = PureWhite) },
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
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Cuéntanos más sobre tu acuario",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = PureWhite,
                    modifier = Modifier.padding(bottom = 32.dp)
                )

                OutlinedTextField(
                    value = tankName,
                    onValueChange = { tankName = it },
                    label = { Text("Nombre del Acuario") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = PureWhite,
                        unfocusedTextColor = PureWhite,
                        focusedLabelColor = PureWhite,
                        unfocusedLabelColor = PureWhite.copy(alpha = 0.7f),
                        focusedBorderColor = PureWhite,
                        unfocusedBorderColor = PureWhite.copy(alpha = 0.5f)
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = capacity,
                    onValueChange = { capacity = it },
                    label = { Text("Capacidad (Litros)") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = PureWhite,
                        unfocusedTextColor = PureWhite,
                        focusedLabelColor = PureWhite,
                        unfocusedLabelColor = PureWhite.copy(alpha = 0.7f),
                        focusedBorderColor = PureWhite,
                        unfocusedBorderColor = PureWhite.copy(alpha = 0.5f)
                    )
                )

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = { /* TODO: Selector de fotos */ },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = PureWhite.copy(alpha = 0.1f)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.PhotoCamera, contentDescription = null, tint = PureWhite)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Subir Fotos", color = PureWhite)
                }

                Spacer(modifier = Modifier.height(48.dp))

                Button(
                    onClick = { if (tankName.isNotBlank() && capacity.isNotBlank()) onNext(tankName, capacity) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    enabled = tankName.isNotBlank() && capacity.isNotBlank(),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
                ) {
                    Text("Siguiente", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
