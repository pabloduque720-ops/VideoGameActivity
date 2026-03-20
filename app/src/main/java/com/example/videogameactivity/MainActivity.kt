package com.example.videogameactivity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.videogameactivity.ui.navigation.AppNavGraph
import com.example.videogameactivity.ui.theme.VideogameActivityTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VideogameActivityTheme {
                AppNavGraph()
            }
        }
    }
}