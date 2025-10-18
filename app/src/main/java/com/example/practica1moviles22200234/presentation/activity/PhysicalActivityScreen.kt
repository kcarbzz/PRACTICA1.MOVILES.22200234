package com.example.practica1moviles22200234.presentation.activity

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhysicalActivityScreen(navController: NavController) {
    var activityType by remember { mutableStateOf("Correr") }
    var duration by remember { mutableStateOf("") }
    var intensity by remember { mutableStateOf("Media") }
    var result by remember { mutableStateOf("") }
    val context = LocalContext.current
    val activityOptions = listOf("Correr", "Caminar", "Nadar", "Ciclismo", "Yoga")
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
            OutlinedTextField(
                value = activityType,
                onValueChange = {},
                readOnly = true,
                label = { Text("Tipo de actividad") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier.fillMaxWidth().menuAnchor()
            )
            ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                activityOptions.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            activityType = option
                            expanded = false
                        }
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = duration,
            onValueChange = { duration = it },
            label = { Text("Duración (minutos)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(selected = intensity == "Baja", onClick = { intensity = "Baja" })
            Text("Baja")
            RadioButton(selected = intensity == "Media", onClick = { intensity = "Media" })
            Text("Media")
            RadioButton(selected = intensity == "Alta", onClick = { intensity = "Alta" })
            Text("Alta")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            if (duration.isBlank()) {
                Toast.makeText(context, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show()
                return@Button
            }
            val durationValue = duration.toIntOrNull()
            if (durationValue == null || durationValue <= 0) {
                Toast.makeText(context, "La duración en minutos debe ser entera positiva", Toast.LENGTH_SHORT).show()
                return@Button
            }
            val caloriesPerMinute = when (activityType) {
                "Correr" -> 10
                "Caminar" -> 5
                "Nadar" -> 8
                "Ciclismo" -> 7
                "Yoga" -> 4
                else -> 0
            }
            val intensityFactor = when (intensity) {
                "Baja" -> 0.8
                "Media" -> 1.0
                "Alta" -> 1.2
                else -> 1.0
            }
            val caloriesBurned = caloriesPerMinute * durationValue * intensityFactor
            result = "Calorías quemadas: %.2f".format(caloriesBurned)
        }) {
            Text("Calcular")
        }
        Spacer(modifier = Modifier.height(16.dp))
        if (result.isNotBlank()) {
            Text(result)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.popBackStack() }) {
            Text("Volver al menú principal")
        }
    }
}
