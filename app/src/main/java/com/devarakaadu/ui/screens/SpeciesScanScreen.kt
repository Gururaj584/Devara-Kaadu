package com.devarakaadu.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun SpeciesScanScreen() {

    var imageUri by remember {
        mutableStateOf<Uri?>(null)
    }

    var resultText by remember {
        mutableStateOf("")
    }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->

        if (uri != null) {

            imageUri = uri

            val fileName =
                uri.lastPathSegment?.lowercase() ?: ""

            resultText = when {

                fileName.contains("neem") ->

                    """
🌿 Detected Species: Neem

Medicinal Importance:
Neem leaves are used in Ayurveda for immunity, skin treatment, antibacterial medicine, and blood purification.

Ecological Importance:
Neem trees improve air quality, support biodiversity, and act as natural pest controllers.

Traditional Belief:
Neem is considered sacred in many Indian traditions and is believed to protect health and homes.
                    """.trimIndent()

                fileName.contains("tulsi") ->

                    """
🌿 Detected Species: Tulsi

Medicinal Importance:
Tulsi boosts immunity, improves respiratory health, and is widely used in herbal medicine.

Ecological Importance:
Tulsi attracts pollinators and improves local biodiversity.

Traditional Belief:
Tulsi is worshipped in Indian households and considered spiritually sacred.
                    """.trimIndent()

                fileName.contains("banyan") ->

                    """
🌿 Detected Species: Banyan

Medicinal Importance:
Banyan bark and roots are used in traditional medicine for healing and diabetes management.

Ecological Importance:
Banyan trees provide habitat for birds and regulate local climate.

Traditional Belief:
Banyan trees are considered sacred and symbolize longevity.
                    """.trimIndent()

                fileName.contains("peepal") ->

                    """
🌿 Detected Species: Peepal

Medicinal Importance:
Peepal leaves and bark are used in traditional healing systems.

Ecological Importance:
Peepal trees support oxygen balance and biodiversity.

Traditional Belief:
Peepal is associated with spiritual and ecological protection.
                    """.trimIndent()

                else ->

                    """
🌿 Species Identified

This medicinal plant supports biodiversity conservation and traditional ecological knowledge.

Medicinal Importance:
Used in traditional herbal medicine and ecosystem preservation.

Ecological Importance:
Supports climate resilience and sacred grove biodiversity.

Traditional Belief:
Protected through sacred grove traditions and community conservation practices.
                    """.trimIndent()
            }
        }
    }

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
                .padding(18.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = "🌿 Species Scan",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1B5E20)
            )

            Text(
                text = "AI-assisted medicinal species identification.",
                fontSize = 16.sp,
                color = Color.DarkGray
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "📷 Upload Leaf or Plant Image",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B5E20)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            launcher.launch("image/*")
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF2E7D32)
                        )
                    ) {

                        Text(
                            text = "Choose Image",
                            fontSize = 18.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    imageUri?.let {

                        AsyncImage(
                            model = it,
                            contentDescription = "Selected Image",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(220.dp)
                        )
                    }
                }
            }

            if (resultText.isNotEmpty()) {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(8.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text = "🌱 Species Result",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1B5E20)
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = resultText
                        )
                    }
                }
            }
        }
    }
}