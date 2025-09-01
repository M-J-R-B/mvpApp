package com.example.mvpapp.ui.changePassword

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.mvpapp.R

class ChangePasswordActivity : AppCompatActivity(), ChangePasswordView{
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_change_password)

        val etOldPassword = findViewById<EditText>(R.id.etOldPass)
        val etNewPassword = findViewById<EditText>(R.id.etNewPass)

        val btnChangePass = findViewById<Button>(R.id.btnChangePassword)

        val presenter = ChangePasswordPresenter(this)

        btnChangePass.setOnClickListener {
            val oldPass = etOldPassword.text.toString()
            val newPass = etNewPassword.text.toString()


            presenter.changePassword(oldPass, newPass)


        }

    }

    override fun showPasswordChangedSuccess() {
        Toast.makeText(this,"Success: Password changed", Toast.LENGTH_LONG).show()
    }

    override fun showPasswordChangedError() {
        Toast.makeText(this,"Error: Password do not match or needs 6 characters", Toast.LENGTH_LONG).show()
    }
}