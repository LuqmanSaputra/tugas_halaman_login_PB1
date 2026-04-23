package com.example.tugas_halaman_login

//import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Light Mode force
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)

        enableEdgeToEdge()
        setContentView(R.layout.activity_dashboard)

        // Error ID 'main' akan hilang karena sudah ditambahkan di XML
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 1. Inisialisasi View
        val tvGreeting = findViewById<TextView>(R.id.tvGreeting)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        // 2. Mengambil data dari database local
        val sharedPref = getSharedPreferences("UserStorage", MODE_PRIVATE)
        val name = sharedPref.getString("saved_name", "Pengguna")

        // 3. Menampilkan nama di dashboard
        tvGreeting.text = getString(R.string.greeting, name)

        // 4. logic Tombol Logout
        btnLogout.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}