package com.example.mvpapp.ui

class LoginPresenter (val view: LoginView){

    private val loginModel = LoginModel()

    fun login (username: String, password: String) {
        if (loginModel.isValidCredentials(username, password)) {
            view.showLoginSuccess()
        } else {
            view.showLoginError()
        }
    }
}