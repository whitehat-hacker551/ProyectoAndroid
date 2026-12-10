package com.example.actscaffold.screens.admin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.actscaffold.data.repository.LocalUsersRepository
import com.example.actscaffold.domain.model.User
import com.example.actscaffold.ui.theme.RoyalBlue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminScreen(user: String, onBack: () -> Unit) {
    val repository = remember { LocalUsersRepository() }
    val contentIndex = rememberSaveable { mutableStateOf(0) }

    val usersList = remember {
        val list = mutableStateListOf<User>()
        list.addAll(repository.getAllUsers())
        list
    }
    val filteredUsers = filterUserList(usersList, contentIndex.value, "Admin")
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Bienvenido ${getNameCleared(user)}",
                        color = Color.White,
                        fontSize = 24.sp,
                        fontStyle = FontStyle.Italic
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver atrás",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = RoyalBlue)
            )
        },
        bottomBar = {
            AdminBottomBar(
                selectedCategory = contentIndex.value,
                onCategorySelected = { contentIndex.value = it }
            )
        },
        floatingActionButton = {
            AdminAddUserFAB(onShowDialogChange = { showDialog = it })
        }
    ) { innerPadding ->
        AdminContent(
            innerPadding = innerPadding,
            usersList = filteredUsers
        )

        if (showDialog) {
            AddUserModal(
                onDismiss = { showDialog = false },
                onAddUser = { newUser ->
                    usersList.add(newUser)
                    showDialog = false
                }
            )
        }
    }
}

@Composable
fun AdminContent(innerPadding: PaddingValues, usersList: List<User>) {
    Box(
        modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize()
    ) {
        if (usersList.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No hay usuarios registrados",
                    fontSize = 20.sp,
                    color = Color.Gray
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(usersList) { userItem ->
                    UserCard(user = userItem)
                }
            }
        }
    }
}

@Composable
fun UserCard(user: User) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color.White,
            contentColor = Color.Black
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = user.nombre,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Email: ${user.email}",
                fontSize = 14.sp,
                color = Color.DarkGray
            )
            Text(
                text = "Rol: ${user.rol}",
                fontSize = 14.sp,
                color = RoyalBlue,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun AddUserModal(
    onDismiss: () -> Unit,
    onAddUser: (User) -> Unit
) {
    var nombre by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var rol by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Añadir Nuevo Usuario",
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = rol,
                    onValueChange = { rol = it },
                    label = { Text("Rol") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (nombre.isNotBlank()) {
                        onAddUser(
                            User(
                                nombre = nombre,
                                email = email,
                                rol = rol.ifBlank { "Empleado" })
                        )
                    }
                }
            ) {
                Text("Añadir")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}

@Composable
fun AdminBottomBar(
    selectedCategory: Int = 0,
    onCategorySelected: (Int) -> Unit = {}
) {
    val itemColors = NavigationBarItemDefaults.colors(
        selectedIconColor = RoyalBlue,
        selectedTextColor = Color.White,
        unselectedIconColor = Color.LightGray,
        unselectedTextColor = Color.LightGray
    )

    NavigationBar(
        containerColor = RoyalBlue,
        contentColor = Color.White
    ) {
        NavigationBarItem(
            selected = selectedCategory == 0,
            onClick = { onCategorySelected(0) },
            icon = {
                Icon(
                    imageVector = Icons.Default.Group,
                    contentDescription = "Todos"
                )
            },
            label = { Text("Todos") },
            colors = itemColors
        )

        NavigationBarItem(
            selected = selectedCategory == 1,
            onClick = { onCategorySelected(1) },
            icon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Empleados"
                )
            },
            label = { Text("Empleados") },
            colors = itemColors
        )

        NavigationBarItem(
            selected = selectedCategory == 2,
            onClick = { onCategorySelected(2) },
            icon = {
                Icon(
                    imageVector = Icons.Default.AdminPanelSettings,
                    contentDescription = "Administradores"
                )
            },
            label = { Text("Administradores") },
            colors = itemColors
        )
    }
}
