package com.example.actscaffold.screens.home

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeContent(innerPadding: PaddingValues, numFichaje:String,onNumFichajeChange:(String)-> Unit){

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