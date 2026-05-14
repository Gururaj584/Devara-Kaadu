package com.devarakaadu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.devarakaadu.ui.AppNavigation
import com.devarakaadu.ui.theme.DevaraKaaduTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            DevaraKaaduTheme {
                AppNavigation()
            }
        }
    }
}