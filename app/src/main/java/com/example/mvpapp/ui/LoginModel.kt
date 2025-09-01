package com.example.mvpapp.ui

class LoginModel {
    fun isValidCredentials(username: String, password: String): Boolean {
        return  !username.isNullOrEmpty() && !password.isNullOrEmpty()

    }
}
