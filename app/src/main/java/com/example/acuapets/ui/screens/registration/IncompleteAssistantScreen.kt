package com.example.acuapets.ui.screens.registration

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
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
fun IncompleteAssistantScreen(
    onFinish: (String, String) -> Unit,
    onBack: () -> Unit
) {
    var expandedHave by remember { mutableStateOf(false) }
    var selectedHave by remember { mutableStateOf("") }
    val haveOptions = listOf(
        "Solo la urna",
        "Urna y filtro",
        "Equipo completo (Filtro, luz, calentador)",
        "Urna, filtro y luz",
        "Nada aún"
    )

    var expandedWant by remember { mutableStateOf(false) }
    var selectedWant by remember { mutableStateOf("") }
    val wantOptions = listOf(
        "Acuario comunitario de agua dulce",
        "Acuario plantado (Aquascaping)",
        "Gambario (Solo gambas)",
        "Acuario de agua salada (Marino)",
        "Acuario para peces de cría",
        "Acuario para principiantes"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Asistente de Planeación", color = PureWhite) },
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
                    text = "Personaliza tu proyecto",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = PureWhite,
                    modifier = Modifier.padding(bottom = 32.dp)
                )

                // Dropdown: ¿Qué tienes ya?
                Text(
                    text = "¿Qué equipo tienes ya?",
                    color = PureWhite,
                    fontSize = 16.sp,
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                )
                ExposedDropdownMenuBox(
                    expanded = expandedHave,
                    onExpandedChange = { expandedHave = !expandedHave },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = selectedHave,
                        onValueChange = {},
                        readOnly = true,
                        placeholder = { Text("Selecciona una opción...") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedHave) },
                        modifier = Modifier.menuAnchor().fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = dropdownTextFieldColors()
                    )
                    ExposedDropdownMenu(
                        expanded = expandedHave,
                        onDismissRequest = { expandedHave = false },
                        modifier = Modifier.background(OceanBlue)
                    ) {
                        haveOptions.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option, color = PureWhite) },
                                onClick = {
                                    selectedHave = option
                                    expandedHave = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Dropdown: ¿Qué quieres tener?
                Text(
                    text = "¿Qué objetivo tienes?",
                    color = PureWhite,
                    fontSize = 16.sp,
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                )
                ExposedDropdownMenuBox(
                    expanded = expandedWant,
                    onExpandedChange = { expandedWant = !expandedWant },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = selectedWant,
                        onValueChange = {},
                        readOnly = true,
                        placeholder = { Text("Selecciona tu objetivo...") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedWant) },
                        modifier = Modifier.menuAnchor().fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = dropdownTextFieldColors()
                    )
                    ExposedDropdownMenu(
                        expanded = expandedWant,
                        onDismissRequest = { expandedWant = false },
                        modifier = Modifier.background(OceanBlue)
                    ) {
                        wantOptions.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option, color = PureWhite) },
                                onClick = {
                                    selectedWant = option
                                    expandedWant = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(48.dp))

                Button(
                    onClick = { onFinish(selectedHave, selectedWant) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    enabled = selectedHave.isNotBlank() && selectedWant.isNotBlank(),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
                ) {
                    Text("Generar Plan con Gemini IA", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Text(
                    text = "Analizaremos tu selección para darte consejos paso a paso sobre el ciclado, el agua y las especies compatibles.",
                    color = PureWhite.copy(alpha = 0.6f),
                    fontSize = 13.sp,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    lineHeight = 18.sp
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun dropdownTextFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedTextColor = PureWhite,
    unfocusedTextColor = PureWhite,
    focusedLabelColor = PureWhite,
    unfocusedLabelColor = PureWhite.copy(alpha = 0.7f),
    focusedBorderColor = PureWhite,
    unfocusedBorderColor = PureWhite.copy(alpha = 0.5f),
    focusedTrailingIconColor = PureWhite,
    unfocusedTrailingIconColor = PureWhite,
    focusedPlaceholderColor = PureWhite.copy(alpha = 0.5f),
    unfocusedPlaceholderColor = PureWhite.copy(alpha = 0.5f)
)
