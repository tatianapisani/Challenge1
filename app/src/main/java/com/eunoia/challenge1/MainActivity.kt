package com.eunoia.challenge1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.eunoia.challenge1.ui.screens.LoginScreen
import com.eunoia.challenge1.ui.screens.RegisterScreen
import com.eunoia.challenge1.ui.screens.WelcomeScreen
import com.eunoia.challenge1.ui.theme.Challenge1Theme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Challenge1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    WelcomeScreen(modifier = Modifier.padding(innerPadding))
                    //LoginScreen()
                    //RegisterScreen()
                }
            }
        }
    }
}




