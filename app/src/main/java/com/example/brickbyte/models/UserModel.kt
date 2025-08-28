package com.example.bruh.models

data class UserModel(
    val fullname: String = "",
    val email: String = "",
    val phoneNumber: String = "",
    val apartmentName: String = "",
    val imageUrl: String? = null,
    val userId: String = ""
)
