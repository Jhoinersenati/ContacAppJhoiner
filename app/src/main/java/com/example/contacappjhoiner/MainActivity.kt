package com.example.contacappjhoiner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.contacappjhoiner.ui.navigation.AppNavigation
import com.example.contacappjhoiner.ui.theme.ContacAppJhoinerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ContacAppJhoinerTheme {
                AppNavigation()
            }
        }
    }
}
