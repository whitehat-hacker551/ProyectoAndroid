package com.example.actscaffold.screens.login

import android.app.Activity
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.GMobiledata
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.actscaffold.R
import com.example.actscaffold.ui.theme.RoyalBlue
import kotlin.math.log


@Composable
fun LoginScreen(loginViewModel:LoginViewModel,navtoHome: (String) -> Unit, navtoAdmin: (String) -> Unit = {}){

    Box(

        modifier = Modifier
            .fillMaxSize()
            .background(color = RoyalBlue)
    ) {

        Navbar(
            modifier = Modifier.align(Alignment.TopCenter)
        )

        Card(
            modifier = Modifier.align(Alignment.TopCenter).padding(top = 150.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 50.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White,
                contentColor = Color.Black,
                disabledContainerColor = Color.White,
                disabledContentColor = Color.Black
            )
        ) {
            Text(text = "Employee Checker 1.0", modifier = Modifier.padding(10.dp))
            Text(text="David Gabriel Calinescu", modifier = Modifier.padding(10.dp))
        }


        Box(
            modifier = Modifier.align(Alignment.Center)

        ) {

            FieldSection(navtoHome = navtoHome, navtoAdmin = navtoAdmin,loginViewModel)
        }
        val context = LocalContext.current

        FABButton(context, Modifier.align(Alignment.BottomEnd).padding(bottom =90.dp, end = 20.dp))
    }
}
@Composable
fun Navbar(modifier: Modifier = Modifier) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = Color.White)
            .height(100.dp)
            .padding(top = 40.dp),
        horizontalArrangement = Arrangement.Center
    ) {
        LogoImage()
    }
}

@Composable
fun FieldSection(navtoHome: (String) -> Unit, navtoAdmin: (String) -> Unit ,loginViewModel: LoginViewModel) {
    val nombre by loginViewModel.userName.observeAsState("")
    val password by loginViewModel.password.observeAsState("")
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)

    ) {
        NombreTextField(
            nombre=nombre,
            onNombreChange = { loginViewModel.onLoginChange(it,password)}
        )
        PasswordTextField(
            password=password,
            onPasswordChange={ loginViewModel.onLoginChange(nombre,it) }
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            SignInButton(nombre = nombre, password = password, navtoHome = navtoHome, navtoAdmin = navtoAdmin)
            SignUpButton()
        }
        SignInWithGoogleButton()
    }
}

@Composable
fun SignInButton(nombre: String, password: String, navtoHome: (String) -> Unit, navtoAdmin: (String) -> Unit = {}) {
    Button(
        onClick = {
            val userNombre = if (nombre.isBlank()) "Admin" else nombre
            if (password == "admin") {
                navtoAdmin(userNombre)
            } else {
                navtoHome(userNombre)
            }
        },
        colors = ButtonColors(
            containerColor = Color.White,
            contentColor = Color.Black,
            disabledContainerColor = Color.White,
            disabledContentColor = Color.Black
        )
    ) {
        Text(text = "Inicia Sesión",)
    }
}

@Composable
fun SignUpButton() {
    Button(
        onClick = {},
        colors = ButtonColors(
            containerColor = Color.White,
            contentColor = Color.Black,
            disabledContainerColor = Color.White,
            disabledContentColor = Color.Black
        )
    ) {
        Text(
            text = "Registrate",
            modifier = Modifier.background(color = Color.White)
        )
    }
}

@Composable
fun SignInWithGoogleButton() {
    val toast = Toast.makeText(LocalContext.current, "No implementado", Toast.LENGTH_SHORT)
    Button(
        onClick = { toast.show() },
        colors = ButtonColors(
            containerColor = Color.White,
            contentColor = Color.Black,
            disabledContainerColor = Color.White,
            disabledContentColor = Color.Black
        )
    ) {
        Icon(
            imageVector = Icons.Filled.GMobiledata,
            contentDescription = "Google Login"
        )
    }
}

@Composable
fun NombreTextField(nombre: String,onNombreChange: (String) -> Unit) {

    val keyboardController = LocalSoftwareKeyboardController.current

    TextField(
        value = nombre,
        onValueChange = {onNombreChange(it)},
        label = {
            Text(
                text = "Nombre",
                color = Color.Black
            )
        },
        placeholder = {
            Text("Luis 123...")
        },
        colors = TextFieldDefaults.colors(
            focusedTextColor = Color.Black,
            unfocusedTextColor = Color.Black,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
        ), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
        keyboardActions = KeyboardActions(
            onDone = { keyboardController?.hide() }
        )
    )
}

@Composable
fun PasswordTextField(password:String,onPasswordChange:(String)->Unit) {
    val keyboardController = LocalSoftwareKeyboardController.current
    var passVisibility by rememberSaveable { mutableStateOf(false) }

    OutlinedTextField(
        value = password,
        onValueChange = {onPasswordChange(it)},
        label = {
            Text(
                text = "Contraseña",
                color = Color.Black
            )
        },
        modifier = Modifier.background(color = Color.White),
        placeholder = {
            Text(text = "1234...")
        }, colors = TextFieldDefaults.colors(
            focusedTextColor = Color.Black,
            unfocusedTextColor = Color.Black,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
        ), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        keyboardActions = KeyboardActions(
            onDone = { keyboardController?.hide() }),
        visualTransformation = if (passVisibility)
            VisualTransformation.None
        else PasswordVisualTransformation(),
        trailingIcon = {
            val image = if (passVisibility) Icons.Filled.Visibility else Icons.Filled.VisibilityOff

            IconButton(onClick = { passVisibility = !passVisibility}) {
                Icon(imageVector = image, contentDescription = "Mostrar/ocultar contraseña")
            }
        }
    )

}

@Composable
fun LogoImage() {
    val border = 4.dp
    Image(
        painter = painterResource(id = R.drawable.busc),
        contentDescription =
            "img",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .size(150.dp)

            .padding(border)
            .clip(CircleShape)
    )

}
@Composable
fun FABButton(context: Context,modifier: Modifier= Modifier){
    FloatingActionButton(
        onClick = {
            (context as? Activity)?.finish()
        },

        containerColor = Color.White
        ,modifier=modifier
    ) {
        Icon(
            imageVector = Icons.Filled.Close,
            tint = Color.Black,
            contentDescription = "Hola",
        )
    }
}
