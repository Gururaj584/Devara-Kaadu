package com.devarakaadu.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.devarakaadu.model.Grove
import com.devarakaadu.viewmodel.GroveViewModel

@Composable
fun AddGroveScreen() {

    val vm: GroveViewModel = viewModel()

    var name by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var groveType by remember { mutableStateOf("") }
    var myth by remember { mutableStateOf("") }
    var scientificFact by remember { mutableStateOf("") }
    var rareSpecies by remember { mutableStateOf("") }
    var waterSource by remember { mutableStateOf("") }
    var conservationStatus by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFFE8F5E9),
                        Color(0xFFC8E6C9)
                    )
                )
            )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "🌱 Add Sacred Grove",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1B5E20)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {

                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Grove Name") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = location,
                        onValueChange = { location = it },
                        label = { Text("Location") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = groveType,
                        onValueChange = { groveType = it },
                        label = { Text("Grove Type (Kaavu/Bana/Devrai)") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = myth,
                        onValueChange = { myth = it },
                        label = { Text("Traditional Belief / Myth") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3
                    )

                    OutlinedTextField(
                        value = scientificFact,
                        onValueChange = { scientificFact = it },
                        label = { Text("Scientific Fact") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3
                    )

                    OutlinedTextField(
                        value = rareSpecies,
                        onValueChange = { rareSpecies = it },
                        label = { Text("Rare Species") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = waterSource,
                        onValueChange = { waterSource = it },
                        label = { Text("Water Source") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = conservationStatus,
                        onValueChange = { conservationStatus = it },
                        label = { Text("Conservation Status") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = description,
                        onValueChange = { description = it },
                        label = { Text("Description") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 4
                    )

                    Button(
                        onClick = {

                            val lat: Double
                            val lng: Double

                            when (location.lowercase()) {

                                "mangalore, karnataka" -> {
                                    lat = 12.9141
                                    lng = 74.8560
                                }

                                "kodagu, karnataka" -> {
                                    lat = 12.3375
                                    lng = 75.8069
                                }

                                "udupi, karnataka" -> {
                                    lat = 13.3409
                                    lng = 74.7421
                                }

                                "shivamogga, karnataka" -> {
                                    lat = 13.9299
                                    lng = 75.5681
                                }

                                "wayanad, kerala" -> {
                                    lat = 11.6854
                                    lng = 76.1320
                                }

                                "kochi, kerala" -> {
                                    lat = 9.9312
                                    lng = 76.2673
                                }

                                else -> {
                                    lat = 10.8505
                                    lng = 76.2711
                                }
                            }

                            vm.insert(
                                Grove(
                                    name = name,
                                    location = location,
                                    groveType = groveType,
                                    myth = myth,
                                    scientificFact = scientificFact,
                                    rareSpecies = rareSpecies,
                                    waterSource = waterSource,
                                    conservationStatus = conservationStatus,
                                    description = description,
                                    latitude = lat,
                                    longitude = lng
                                )
                            )

                            name = ""
                            location = ""
                            groveType = ""
                            myth = ""
                            scientificFact = ""
                            rareSpecies = ""
                            waterSource = ""
                            conservationStatus = ""
                            description = ""
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(55.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF2E7D32)
                        )
                    ) {

                        Text(
                            text = "Save Grove",
                            fontSize = 18.sp
                        )
                    }
                }
            }
        }
    }
}