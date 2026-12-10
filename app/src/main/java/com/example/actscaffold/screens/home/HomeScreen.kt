package com.example.actscaffold.screens.home

import android.app.Activity
import android.content.Context
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavKey
import com.example.actscaffold.ui.theme.RoyalBlue

@Composable
fun HomeScreen(user: String, onBack: () -> Unit) {
    val context = LocalContext.current
    var numFichajeEntrada by rememberSaveable { mutableStateOf("") }
    var numFichajeSalida by rememberSaveable { mutableStateOf("") }
    var selectedCategory by rememberSaveable { mutableStateOf(0) }

    val currentNumFichaje = if (selectedCategory == 0) numFichajeEntrada else numFichajeSalida

    Scaffold(
        topBar = { HomeTopBar(user, onBack = onBack) },
        bottomBar = {
            MyBottomBar(
                selectedCategory = selectedCategory,
                onCategorySelected = { selectedCategory = it }
            )
        },
        floatingActionButton = { MYFABButton(context) }
    ) { innerPadding ->
        HomeContent(
            innerPadding = innerPadding,
            numFichaje = currentNumFichaje,
            onNumFichajeChange = { nuevoValor ->
                if (selectedCategory == 0) numFichajeEntrada = nuevoValor
                else numFichajeSalida = nuevoValor
            }
        )
    }
}

@Composable
fun MyBottomBar(
    selectedCategory: Int = 0,
    onCategorySelected: (Int) -> Unit = {}
){
    NavigationBar(
        containerColor = RoyalBlue,
        contentColor = Color.White
    ) {
        NavigationBarItem(
            selected = selectedCategory == 0,
            onClick = { onCategorySelected(0) },
            icon = {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.Login,
                    contentDescription = "Fichajes de entrada"
                )
            },
            label = { Text("Fichajes de entrada") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = RoyalBlue,
                selectedTextColor = Color.White,
                unselectedIconColor = Color.LightGray,
                unselectedTextColor = Color.LightGray
            )
        )

        NavigationBarItem(
            selected = selectedCategory == 1,
            onClick = { onCategorySelected(1) },
            icon = {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.Logout,
                    contentDescription = "Fichajes de salida"
                )
            },
            label = { Text("Fichajes de salida") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = RoyalBlue,
                selectedTextColor = Color.White,
                unselectedIconColor = Color.LightGray,
                unselectedTextColor = Color.LightGray
            )
        )
    }
}
