package com.devarakaadu.ui.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

import com.devarakaadu.viewmodel.GroveViewModel

import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng

import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

@Composable
fun MapScreen() {

    val vm: GroveViewModel = viewModel()

    val groves by vm.groves.collectAsState()

    val defaultLocation = LatLng(10.8505, 76.2711)

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(defaultLocation, 7f)
    }

    GoogleMap(
        modifier = Modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState
    ) {

        groves.forEach { grove ->

            Marker(
                state = MarkerState(
                    position = LatLng(
                        grove.latitude,
                        grove.longitude
                    )
                ),
                title = grove.name,
                snippet = grove.location
            )
        }
    }
}