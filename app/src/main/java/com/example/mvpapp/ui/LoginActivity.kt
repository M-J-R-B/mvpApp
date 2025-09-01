package com.example.mvpapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.mvpapp.R
import com.example.mvpapp.ui.changePassword.ChangePasswordActivity

class LoginActivity : AppCompatActivity(), LoginView{
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)



        val btnChangePassword = findViewById<Button>(R.id.btnChangePassword)

        btnChangePassword.setOnClickListener {
            Intent(this, ChangePasswordActivity::class.java).also {
                startActivity(it)
            }
        }

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)

        val presenter = LoginPresenter(this)


        btnLogin.setOnClickListener {
            val username = etUsername.text.toString()
            val password = etPassword.text.toString()
            presenter.login(username,password)

        }


    }

    override fun showLoginSuccess() {
        Toast.makeText(this, "Login Success", Toast.LENGTH_LONG).show()
    }

    override fun showLoginError() {
        Toast.makeText(this, "Login Error", Toast.LENGTH_LONG).show()
    }


}