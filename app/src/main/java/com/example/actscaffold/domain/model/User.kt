package com.example.actscaffold.domain.model

data class User(
    val nombre: String="",
    val email: String="",
    val rol: String=""
)

fun getInitialUsers()=listOf(
    User("David","dcalinescu00@gmail.com","empleado"),
    User("Juan","juan255@gmail.com","empleado"),
    User("Pedro","pedro2007@gmail.com","administrador")
)
