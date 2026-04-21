package com.example.tugas_halaman_login

//import android.content.Context
import android.graphics.Color
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.graphics.toColorInt // Import untuk .toColorInt()
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible // Import untuk .isVisible

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvTitle = findViewById<TextView>(R.id.tvTitle)
        val tvSubtitle = findViewById<TextView>(R.id.tvSubtitle)
        val btnTabMasuk = findViewById<Button>(R.id.btnTabMasuk)
        val btnTabDaftar = findViewById<Button>(R.id.btnTabDaftar)
        val etFullName = findViewById<EditText>(R.id.etFullName)
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val tvShowPassword = findViewById<TextView>(R.id.tvShowPassword)
        val loginOptions = findViewById<View>(R.id.loginOptions)
        val btnAction = findViewById<Button>(R.id.btnLogin)

        // 2. Logic Tab DAFTAR
        btnTabDaftar.setOnClickListener {
            etFullName.text.clear()
            etUsername.text.clear()
            etPassword.text.clear()

            btnTabDaftar.setBackgroundResource(R.drawable.rounded_input)
            btnTabDaftar.setTextColor("#2563EB".toColorInt()) // Perbaikan Warning toColorInt
            btnTabMasuk.setBackgroundColor(Color.TRANSPARENT)
            btnTabMasuk.setTextColor("#64748B".toColorInt())

            tvTitle.text = getString(R.string.title_daftar) // Perbaikan Warning hardcoded string
            tvSubtitle.text = getString(R.string.subtitle_daftar)
            etFullName.isVisible = true // Perbaikan Warning .isVisible
            loginOptions.isVisible = false
            btnAction.text = getString(R.string.btn_daftar_sekarang)
        }

        // 3. Logic Tab MASUK
        btnTabMasuk.setOnClickListener {
            etFullName.text.clear()
            etUsername.text.clear()
            etPassword.text.clear()

            btnTabMasuk.setBackgroundResource(R.drawable.rounded_input)
            btnTabMasuk.setTextColor("#2563EB".toColorInt())
            btnTabDaftar.setBackgroundColor(Color.TRANSPARENT)
            btnTabDaftar.setTextColor("#64748B".toColorInt())

            tvTitle.text = getString(R.string.title_masuk)
            tvSubtitle.text = getString(R.string.subtitle_masuk)
            etFullName.isVisible = false
            loginOptions.isVisible = true
            btnAction.text = getString(R.string.btn_masuk_sekarang)
        }

        // 4. Logic Tombol
        btnAction.setOnClickListener {
            val nameInput = etFullName.text.toString().trim()
            val userInput = etUsername.text.toString().trim()
            val passInput = etPassword.text.toString().trim()

            val sharedPref = getSharedPreferences("UserStorage", MODE_PRIVATE) // Redundant qualifier removed
            val editor = sharedPref.edit()

            if (etFullName.isVisible) { // Menggunakan isVisible
                if (nameInput.isEmpty() || userInput.isEmpty() || passInput.isEmpty()) {
                    Toast.makeText(this, getString(R.string.msg_wajib_isi), Toast.LENGTH_SHORT).show()
                } else {
                    editor.putString("saved_username", userInput)
                    editor.putString("saved_password", passInput)
                    editor.putString("saved_name", nameInput)
                    editor.apply()
                    Toast.makeText(this, getString(R.string.msg_berhasil_daftar), Toast.LENGTH_SHORT).show()
                    btnTabMasuk.performClick()
                }
            } else {
                val registeredUser = sharedPref.getString("saved_username", "luqman")
                val registeredPass = sharedPref.getString("saved_password", "12345")

                if (userInput.isEmpty() || passInput.isEmpty()) {
                    Toast.makeText(this, getString(R.string.msg_kosong), Toast.LENGTH_SHORT).show()
                } else if (userInput == registeredUser && passInput == registeredPass) {
                    val name = sharedPref.getString("saved_name", "Luqman")
                    Toast.makeText(this, "Berhasil masuk! Halo $name", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, getString(R.string.msg_salah), Toast.LENGTH_SHORT).show()
                }
            }
        }

        // 5. Lihat/Sembunyikan Password
        var isPasswordVisible = false
        tvShowPassword.setOnClickListener {
            if (isPasswordVisible) {
                etPassword.transformationMethod = PasswordTransformationMethod.getInstance()
                tvShowPassword.text = getString(R.string.label_lihat)
                isPasswordVisible = false
            } else {
                etPassword.transformationMethod = HideReturnsTransformationMethod.getInstance()
                tvShowPassword.text = getString(R.string.label_tutup)
                isPasswordVisible = true
            }
            etPassword.setSelection(etPassword.text.length)
        }
    }
}