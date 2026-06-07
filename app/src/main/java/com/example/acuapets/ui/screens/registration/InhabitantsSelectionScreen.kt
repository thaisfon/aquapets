package com.example.acuapets.ui.screens.registration

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.acuapets.domain.model.Species
import com.example.acuapets.domain.model.SpeciesType
import com.example.acuapets.ui.theme.DeepSeaBlue
import com.example.acuapets.ui.theme.OceanBlue
import com.example.acuapets.ui.theme.PureWhite

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InhabitantsSelectionScreen(
    onFinish: (List<Species>) -> Unit,
    onBack: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    val selectedSpecies = remember { mutableStateListOf<Species>() }

    // Mock data
    val allSpecies = remember {
        listOf(
            Species("1", "Guppy", SpeciesType.FISH),
            Species("2", "Neon Tetra", SpeciesType.FISH),
            Species("3", "Betta", SpeciesType.FISH),
            Species("4", "Anubias Nana", SpeciesType.PLANT),
            Species("5", "Java Moss", SpeciesType.PLANT),
            Species("6", "Gambas Cherry", SpeciesType.INVERTEBRATE),
            Species("7", "Caracol Manzana", SpeciesType.INVERTEBRATE)
        )
    }

    val filteredSpecies = if (searchQuery.isEmpty()) {
        allSpecies
    } else {
        allSpecies.filter { it.name.contains(searchQuery, ignoreCase = true) }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Seleccionar Habitantes", color = PureWhite) },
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
                    .padding(16.dp)
            ) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Filtrar por nombre...") },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = PureWhite) },
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = PureWhite,
                        unfocusedTextColor = PureWhite,
                        focusedPlaceholderColor = PureWhite.copy(alpha = 0.5f),
                        unfocusedPlaceholderColor = PureWhite.copy(alpha = 0.5f),
                        focusedBorderColor = PureWhite,
                        unfocusedBorderColor = PureWhite.copy(alpha = 0.5f)
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Seleccionados: ${selectedSpecies.size}",
                    color = PureWhite,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(filteredSpecies) { species ->
                        val isSelected = selectedSpecies.any { it.id == species.id }
                        SpeciesItem(
                            species = species,
                            isSelected = isSelected,
                            onToggle = {
                                if (isSelected) {
                                    selectedSpecies.removeAll { it.id == species.id }
                                } else {
                                    selectedSpecies.add(species)
                                }
                            }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { onFinish(selectedSpecies.toList()) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    enabled = selectedSpecies.isNotEmpty(),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
                ) {
                    Text("Finalizar Registro", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun SpeciesItem(
    species: Species,
    isSelected: Boolean,
    onToggle: () -> Unit
) {
    var quantity by remember { mutableStateOf(1) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { onToggle() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) PureWhite.copy(alpha = 0.2f) else PureWhite.copy(alpha = 0.05f)
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(text = species.name, color = PureWhite, fontWeight = FontWeight.SemiBold)
                    val typeName = when(species.type) {
                        SpeciesType.FISH -> "Pez"
                        SpeciesType.PLANT -> "Planta"
                        SpeciesType.INVERTEBRATE -> "Invertebrado"
                        SpeciesType.DECORATION -> "Decoración"
                        else -> "Otro"
                    }
                    Text(text = typeName, color = PureWhite.copy(alpha = 0.6f), fontSize = 12.sp)
                }
                Checkbox(
                    checked = isSelected,
                    onCheckedChange = { onToggle() },
                    colors = CheckboxDefaults.colors(
                        checkedColor = PureWhite,
                        uncheckedColor = PureWhite.copy(alpha = 0.5f),
                        checkmarkColor = OceanBlue
                    )
                )
            }
            
            if (isSelected && species.type != SpeciesType.DECORATION) {
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Cantidad:", color = PureWhite, fontSize = 14.sp)
                    Spacer(modifier = Modifier.width(16.dp))
                    IconButton(onClick = { if (quantity > 1) quantity-- }) {
                        Text("-", color = PureWhite, fontSize = 20.sp)
                    }
                    Text("$quantity", color = PureWhite, fontWeight = FontWeight.Bold)
                    IconButton(onClick = { quantity++ }) {
                        Text("+", color = PureWhite, fontSize = 20.sp)
                    }
                }
            }
        }
    }
}
