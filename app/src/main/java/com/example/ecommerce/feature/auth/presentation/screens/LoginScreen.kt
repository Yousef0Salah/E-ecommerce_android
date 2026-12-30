package com.example.ecommerce.feature.auth.presentation.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.magnifier
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed

@Composable
fun LoginScreen(){
    Scaffold(

    ) { innerPadding ->

        Text(
            "Login Screen",
            modifier = Modifier.padding(innerPadding)
        )
    }
}