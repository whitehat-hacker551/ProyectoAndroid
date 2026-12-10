package com.example.actscaffold.screens.admin

import com.example.actscaffold.domain.model.User

fun filterUserList(userList: List<User>, value: Int, rol: String = ""): List<User> =
    when (value) {
        1 -> userList.filter { it.rol.equals("Empleado", ignoreCase = true) }
        2 -> userList.filter { it.rol.equals("Admin", ignoreCase = true) }
        else -> userList
    }

fun getNameCleared(oldName: String): String {
    val listOfParts = oldName.split('@')
    return listOfParts[0]
}