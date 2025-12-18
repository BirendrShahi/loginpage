package com.example.login_app

import android.adservices.ondevicepersonalization.EventInput
import android.credentials.Credential
import android.nfc.Tag
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.jetbrains.annotations.TestOnly
import java.lang.Math.log
import kotlin.math.log

class MainActivity : AppCompatActivity() {
    lateinit var usernameInput: EditText
    lateinit var passwordInput: EditText
    lateinit var loginBtn: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        usernameInput= findViewById(R.id .username_input)
         passwordInput = findViewById(R.id .password_input)
        loginBtn= findViewById(R.id .login_btn)

        loginBtn.setOnClickListener {
            val username=usernameInput.text.toString()
            val password=passwordInput.text.toString()
            log()("Test Credentians","username:$username and password:$password" )
        }
    }
}
