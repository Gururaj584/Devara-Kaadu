package com.devarakaadu.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {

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
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "🌿 Devara-Kaadu",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1B5E20)
            )

            Text(
                text = "Sacred Grove Sentinel",
                fontSize = 18.sp,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(20.dp))

            // ✅ ADD GROVE
            HomeButton(
                text = "🌱 Add Grove"
            ) {
                navController.navigate("add_grove")
            }

            // ✅ MAP
            HomeButton(
                text = "🗺️ Grove Map"
            ) {
                navController.navigate("map")
            }

            // ✅ ALERT
            HomeButton(
                text = "⚠️ Report Issue"
            ) {
                navController.navigate("alert")
            }

            // ✅ GROVE LIST
            HomeButton(
                text = "🌳 Grove Directory"
            ) {
                navController.navigate("grove_list")
            }
            HomeButton(
                text = "🌿 Species Scan"
            ) {
                navController.navigate("species_scan")
            }

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "About",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Devara-Kaadu helps preserve sacred groves by combining biodiversity awareness, traditional beliefs, and ecological conservation."
                    )
                }
            }
        }
    }
}

@Composable
fun HomeButton(
    text: String,
    onClick: () -> Unit
) {

    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF2E7D32)
        )
    ) {

        Text(
            text = text,
            fontSize = 18.sp
        )
    }
}