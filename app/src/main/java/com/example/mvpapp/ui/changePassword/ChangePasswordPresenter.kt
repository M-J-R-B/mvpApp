package com.example.mvpapp.ui.changePassword

class ChangePasswordPresenter (val view: ChangePasswordView) {

    private val model = ChangePasswordModel()

    fun changePassword (currentPassword: String, newPassword: String) {
        if (model.changePassword(currentPassword, newPassword)) {
            view.showPasswordChangedSuccess()
            finish()
        } else {
            view.showPasswordChangedError()
        }
    }

    private fun finish() {
                    finish()

    }
}