package com.example.tugaspertemuan5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding // Pastikan ini terimport
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.tugaspertemuan5.ui.theme.TugasPertemuan5Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TugasPertemuan5Theme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { paddingValues -> // 1. Menerima parameter paddingValues
                    Navigation(
                        // 2. Meneruskan Modifier dengan padding yang diterima
                        modifier = Modifier.padding(paddingValues)
                    )
                }
            }
        }
    }
}