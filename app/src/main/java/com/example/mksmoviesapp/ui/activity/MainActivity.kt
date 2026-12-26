package com.example.mksmoviesapp.ui.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.mksmoviesapp.ui.graph.AppNavigation
import com.example.mksmoviesapp.ui.theme.MKSMoviesAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
//        window.navigationBarColor = android.graphics.Color.parseColor("0xFF1C1C1C")
        setContent {
            MKSMoviesAppTheme {
                AppNavigation()
            }
        }
    }
}


