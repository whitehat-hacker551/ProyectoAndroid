package com.example.actscaffold

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.actscaffold.navigation.NavigationWrapper
import com.example.actscaffold.ui.theme.ActScaffoldTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            //En los topBars de los Scaffold , no se han puesto los iconos con funcionalidades porque de momento no tengo ningún
            //método en mente que pueda tener sentido en él
            NavigationWrapper()
        }
    }
}

