package com.example.practica1moviles22200234.ui.car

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

val carList = listOf(
    Car("Ferrari", "SF90 Stradale", 507000.0, "https://cdn.motor1.com/images/mgl/kO4g1/s1/ferrari-sf90-stradale.jpg"),
    Car("Lamborghini", "Aventador SVJ", 517770.0, "https://cdn.motor1.com/images/mgl/P32N4/s1/lamborghini-aventador-svj-coupe.jpg"),
    Car("Porsche", "911 GT3 RS", 241300.0, "https://cdn.motor1.com/images/mgl/pA9g3L/s1/porsche-911-gt3-rs-official-images.jpg"),
    Car("McLaren", "720S", 310500.0, "https://cdn.motor1.com/images/mgl/yvMpN/s1/mclaren-720s-by-novitec.jpg"),
    Car("Bugatti", "Chiron Super Sport 300+", 3900000.0, "https://cdn.motor1.com/images/mgl/Bw2AR/s1/bugatti-chiron-super-sport-300.jpg")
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
