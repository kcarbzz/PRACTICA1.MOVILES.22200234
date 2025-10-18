package com.example.practica1moviles22200234.presentation.car

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage

data class Car(
    val brand: String,
    val model: String,
    val price: Double,
    val imageUrl: String
)
//hola
val carList = listOf(
    Car("Ferrari", "SF90 Stradale", 507000.0, "https://images.unsplash.com/photo-1592198084033-aade902d1aae?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTB8fHN1cGVyZGVwb3J0aXZvc3xlbnwwfHwwfHx8MA%3D%3D&fm=jpg&q=60&w=3000"),
    Car("Lamborghini", "Aventador SVJ", 517770.0, "https://images.unsplash.com/photo-1607870379000-1f6d5e892aba?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&q=80&w=1152"),
    Car("Porsche", "911 GT3 RS", 241300.0, "https://images.unsplash.com/photo-1580274455191-1c62238fa333?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8UG9yc2NoZXxlbnwwfHwwfHx8MA%3D%3D&auto=format&fit=crop&q=60&w=500"),
    Car("McLaren", "720S", 310500.0, "https://images.unsplash.com/photo-1559294341-92e296808e5d?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8M3x8bWFjbGFyZW58ZW58MHx8MHx8fDA%3D&auto=format&fit=crop&q=60&w=500"),
    Car("Bugatti", "Chiron Super Sport 300+", 3900000.0, "https://images.unsplash.com/photo-1566023888476-6f17e362fbb7?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8M3x8c3VwZXJkZXBvcnRpdm9zfGVufDB8fDB8fHww&auto=format&fit=crop&q=60&w=500")
)

@Composable
fun CarCatalogScreen(navController: NavController) {
    val totalCost = carList.sumOf { it.price }

    Column(modifier = Modifier.padding(16.dp)) {
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(carList) { car ->
                Card(modifier = Modifier.padding(bottom = 16.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        AsyncImage(
                            model = car.imageUrl,
                            contentDescription = null,
                            modifier = Modifier.height(200.dp).fillMaxWidth(),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(modifier = Modifier.fillMaxWidth()) {
                            Text(text = "Marca: ")
                            Text(text = car.brand)
                        }
                        Row(modifier = Modifier.fillMaxWidth()) {
                            Text(text = "Modelo: ")
                            Text(text = car.model)
                        }
                        Row(modifier = Modifier.fillMaxWidth()) {
                            Text(text = "Precio: $")
                            Text(text = String.format("%.2f", car.price))
                        }
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Costo total de todos los autos: $${String.format("%.2f", totalCost)}")
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.popBackStack() }) {
            Text("Volver al menú principal")
        }
    }
}
