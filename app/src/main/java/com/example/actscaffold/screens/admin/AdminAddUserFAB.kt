package com.example.actscaffold.screens.admin

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.actscaffold.ui.theme.RoyalBlue

@Composable

fun AdminAddUserFAB(onShowDialogChange:(Boolean)->Unit) {
    FloatingActionButton(onClick = { onShowDialogChange(true) }, containerColor= RoyalBlue, contentColor= Color.White) {
        Icon(
            imageVector = Icons.Filled.Add,
            contentDescription = "Añadir Usuario"
        )
    }

}