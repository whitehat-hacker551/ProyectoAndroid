package com.example.actscaffold.screens.home

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavKey
import com.example.actscaffold.ui.theme.RoyalBlue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeTopBar(nombre: String, onBack: () -> Unit){
    TopAppBar(

        title = {Text(
            text = "Bienvenido $nombre",
            color = Color.White,
            fontSize = 30.sp,
            fontStyle = FontStyle.Italic

        )},
        colors= TopAppBarDefaults.topAppBarColors(containerColor = RoyalBlue),
        actions = {
            IconButton(onClick =onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver a HOME", tint = Color.White) }

        }
    )
}