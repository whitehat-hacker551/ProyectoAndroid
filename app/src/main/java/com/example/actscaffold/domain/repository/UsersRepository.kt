package com.example.actscaffold.domain.repository

import com.example.actscaffold.domain.model.User

interface UsersRepository {
    fun getAllUsers():List<User>
}