package com.wartelsuspas.billing.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.wartelsuspas.billing.R
import com.wartelsuspas.billing.manager.PrefManager

class PasswordActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_password)

        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {

            val password = etPassword.text.toString()
            val pref = PrefManager(this)

            if (password == pref.getPassword()){

                startActivity(
                    Intent(this, AdminActivity::class.java)
                )

                finish()

            } else {

                Toast.makeText(
                    this,
                    "Password Salah",
                    Toast.LENGTH_SHORT
                ).show()

            }
        }
    }
}