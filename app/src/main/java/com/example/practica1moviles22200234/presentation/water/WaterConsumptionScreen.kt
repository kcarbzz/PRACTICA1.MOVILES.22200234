package com.example.practica1moviles22200234.presentation.water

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

@Composable
fun WaterConsumptionScreen(navController: NavController) {
    var name by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("Masculino") }
    var result by remember { mutableStateOf("") }
    val context = LocalContext.current

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = weight,
            onValueChange = { weight = it },
            label = { Text("Peso (kg)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(selected = gender == "Masculino", onClick = { gender = "Masculino" })
            Text("Masculino")
            RadioButton(selected = gender == "Femenino", onClick = { gender = "Femenino" })
            Text("Femenino")
            RadioButton(selected = gender == "Sin especificar", onClick = { gender = "Sin especificar" })
            Text("Sin especificar")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            if (name.isBlank() || weight.isBlank()) {
                Toast.makeText(context, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show()
                return@Button
            }
            val weightValue = weight.toDoubleOrNull()
            if (weightValue == null || weightValue <= 5 || weightValue > 200) {
                Toast.makeText(context, "El peso debe ser un número positivo entre 5 y 200", Toast.LENGTH_SHORT).show()
                return@Button
            }
            val genderFactor = when (gender) {
                "Masculino" -> 1.02
                "Femenino" -> 1.01
                else -> 1.00
            }
            val recommendedLiters = weightValue * 0.035 * genderFactor
            result = "$name debe beber aproximadamente %.2f litros de agua al día".format(recommendedLiters)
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
