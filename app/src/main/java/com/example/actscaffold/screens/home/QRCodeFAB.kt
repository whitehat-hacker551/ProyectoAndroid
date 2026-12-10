package com.example.actscaffold.screens.home

import android.app.Activity
import android.content.Context
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun MYFABButton(context: Context){
    FloatingActionButton(
        onClick = {
            (context as? Activity)?.finish()
        },

        containerColor = Color.White

    ) {
        Icon(
            imageVector = Icons.Filled.QrCode2,
            tint = Color.Black,
            contentDescription = "Hola",
        )
    }
}