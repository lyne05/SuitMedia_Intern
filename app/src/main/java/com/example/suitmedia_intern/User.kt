package com.example.suitmedia_intern

data class User(val id: Int, val firstName: String, val lastName: String, val email: String, val avatar: String) {
    val fullName get() = "$firstName $lastName"
}
