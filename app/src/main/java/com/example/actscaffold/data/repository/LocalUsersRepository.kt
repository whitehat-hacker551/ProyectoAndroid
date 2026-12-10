package com.example.actscaffold.data.repository

import com.example.actscaffold.domain.model.User
import com.example.actscaffold.domain.repository.UsersRepository

class LocalUsersRepository:UsersRepository {

    override fun getAllUsers():List<User>{
     return listOf(
         User("David","dcalinescu00@gmail.com","Admin"),
         User("Juan","dcalin00@gmail.com","Empleado"),
         User("Lucas","dcu00@gmail.com","Admin"),
         User("Dani","dnescu00@gmail.com","Empleado"),
         User("Sebas","discu00@gmail.com","Admin"),
         User("Pedro","dnescu0@gmail.com","Empleado"),
         User("Dave","dncu00@gmail.com","Admin"),

     )
    }
}