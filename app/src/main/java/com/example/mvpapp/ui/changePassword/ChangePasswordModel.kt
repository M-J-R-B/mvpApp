package com.example.mvpapp.ui.changePassword

class ChangePasswordModel {

    fun isPasswordValid(password: String): Boolean {
        return password.length >= 6
    }


    fun doPasswordsMatch(newPassword: String, confirmPassword: String): Boolean {
        return newPassword == confirmPassword
    }

    fun changePassword(currentPassword: String, newPassword: String): Boolean {
        return isPasswordValid(currentPassword) && doPasswordsMatch(currentPassword, newPassword)

    }





}