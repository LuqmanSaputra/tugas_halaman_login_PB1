package com.example.tugas_halaman_login

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // Inisialisasi View dari XML
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        // Action Button
        btnLogin.setOnClickListener {
            val usernameInput = etUsername.text.toString().trim()
            val passwordInput = etPassword.text.toString().trim()

            // ketika username & password kosong
            if (usernameInput.isEmpty() || passwordInput.isEmpty()) {
                Toast.makeText(this, "Masukan username/password", Toast.LENGTH_SHORT).show()
            }

            // ketika username & password sesuai yang di daftarkan
            else if (usernameInput == "luqman" && passwordInput == "12345") {
                Toast.makeText(this, "Berhasil masuk", Toast.LENGTH_SHORT).show()
            }

            // ketika username/password tidak sesuai
            else {
                Toast.makeText(this, "Username/Password yang anda masukan salah", Toast.LENGTH_SHORT).show()
            }
        }
    }
}