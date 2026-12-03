package com.example.actscaffold.screens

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
import com.example.actscaffold.ui.theme.RoyalBlue

@Composable
fun HomeScreen(user: String, onBack: () -> Unit){
    val context = LocalContext.current
    var numFichajeEntrada by rememberSaveable { mutableStateOf("") }
    var numFichajeSalida by rememberSaveable { mutableStateOf("") }
    var selectedCategory by rememberSaveable { mutableStateOf(0) }

    val currentNumFichaje = if (selectedCategory == 0) numFichajeEntrada else numFichajeSalida
    val onNumFichajeChange: (String) -> Unit = { nuevoValor ->
        if (selectedCategory == 0) {
            numFichajeEntrada = nuevoValor
        } else {
            numFichajeSalida = nuevoValor
        }
    }

    Scaffold(
        topBar = {MyTopBar(
            user,
            onBack = onBack
        )},
        bottomBar = {MyBottomBar(
            selectedCategory = selectedCategory,
            onCategorySelected = { selectedCategory = it }
        )},
        content = { innerPadding -> MyContent(innerPadding, currentNumFichaje, onNumFichajeChange)},
        contentWindowInsets = ScaffoldDefaults.contentWindowInsets,
        floatingActionButton = {MYFABButton(context)}
    )

}

@Composable
fun MyContent(innerPadding: PaddingValues, numFichaje:String,onNumFichajeChange:(String)-> Unit){

    Box (
        modifier = Modifier.padding(innerPadding).fillMaxSize()
    ) {
        TextField(
            modifier=Modifier.padding(top=20.dp).align(Alignment.TopCenter),
            value=numFichaje,
            onValueChange = onNumFichajeChange
            )



        if(numFichaje.isEmpty()){
            Box(
                modifier=Modifier.fillMaxSize(),
                contentAlignment=Alignment.Center){
                Text(fontSize = 40.sp,
                    text="No hay fichajes")
            }
        }else{
            Text(
                text = "Últimos fichajes",
                fontSize = 30.sp,
                color = Color.Black,
                modifier = Modifier.align(Alignment.TopCenter).padding(bottom=80.dp,top=90.dp)

            )

            LazyColumn(modifier = Modifier.padding(top=150.dp))  {
                val cantidadFichajes = numFichaje.toIntOrNull() ?: 0
                items(cantidadFichajes){
                        index ->
                    Row(
                        modifier = Modifier.fillMaxWidth().border(width = 5.dp, color = Color.Black).padding(30.dp),
                        horizontalArrangement = Arrangement.Center

                    ) {

                        Text(text = "Fichaje $index",
                            fontSize = 20.sp,
                            modifier = Modifier.align(Alignment.CenterVertically)
                        )


                    }
                }

            }
        }


    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyTopBar(nombre:String,onBack: () -> Unit){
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
