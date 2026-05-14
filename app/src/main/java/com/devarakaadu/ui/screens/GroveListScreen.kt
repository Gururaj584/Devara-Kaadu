package com.devarakaadu.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.devarakaadu.viewmodel.GroveViewModel

@Composable
fun GroveListScreen(
    navController: NavController
) {

    val vm: GroveViewModel = viewModel()

    val groveList by vm.groves.collectAsState()

    var searchText by remember {
        mutableStateOf("")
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
                .padding(16.dp)
        ) {

            Text(
                text = "🌳 Sacred Grove Directory",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1B5E20)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Explore biodiversity hotspots, traditional beliefs, and ecological knowledge.",
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = searchText,
                onValueChange = {

                    searchText = it

                    vm.search(it)
                },
                label = {
                    Text("Search Groves")
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(18.dp))

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {

                items(groveList) { grove ->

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
                                text = grove.name,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1B5E20)
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "📍 Location: ${grove.location}"
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = grove.description,
                                maxLines = 3
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            Button(
                                onClick = {

                                    navController.currentBackStackEntry
                                        ?.savedStateHandle
                                        ?.set("grove", grove)

                                    navController.navigate("myth")
                                },
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF2E7D32)
                                )
                            ) {

                                Text(
                                    text = "View Myth & Legend"
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}