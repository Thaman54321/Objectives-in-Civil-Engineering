package com.thamankhadka.civilobjectives

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.thamankhadka.civilobjectives.ui.CivilObjectivesApp
import com.thamankhadka.civilobjectives.ui.theme.CivilObjectivesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CivilObjectivesTheme {
                CivilObjectivesApp()
            }
        }
    }
}
