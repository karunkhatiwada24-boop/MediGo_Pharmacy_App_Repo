package com.example.medigo_project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.medigo_project.ui.navigation.MainAppScreen
import com.example.medigo_project.ui.theme.MediGoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MediGoTheme {
                MainAppScreen()
            }
        }
    }
}
