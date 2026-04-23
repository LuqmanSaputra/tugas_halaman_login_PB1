package com.example.tugas_halaman_login

import android.app.AlertDialog
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.InputType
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
//import androidx.core.graphics.toColorInt
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.core.content.edit
import androidx.core.content.ContextCompat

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

        // 1. Inisialisasi View
        val tvTitle = findViewById<TextView>(R.id.tvTitle)
        val tvSubtitle = findViewById<TextView>(R.id.tvSubtitle)
        val btnTabMasuk = findViewById<Button>(R.id.btnTabMasuk)
        val btnTabDaftar = findViewById<Button>(R.id.btnTabDaftar)
        val etFullName = findViewById<EditText>(R.id.etFullName)
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val tvShowPassword = findViewById<TextView>(R.id.tvShowPassword)
        val tvForgotPassword = findViewById<TextView>(R.id.tvForgotPassword)
        val loginOptions = findViewById<View>(R.id.loginOptions)
        val btnAction = findViewById<Button>(R.id.btnLogin)

        // 2. Logic Tab DAFTAR
        btnTabDaftar.setOnClickListener {
            etFullName.text.clear()
            etUsername.text.clear()
            etPassword.text.clear()

            btnTabDaftar.setBackgroundResource(R.drawable.rounded_input)
            btnTabDaftar.setTextColor(ContextCompat.getColor(this, R.color.blue_dark))
            btnTabMasuk.setBackgroundColor(Color.TRANSPARENT)
            btnTabMasuk.setTextColor(ContextCompat.getColor(this, R.color.teks_kedua))

            tvTitle.text = getString(R.string.title_daftar)
            tvSubtitle.text = getString(R.string.subtitle_daftar)
            etFullName.isVisible = true
            loginOptions.isVisible = false
            btnAction.text = getString(R.string.btn_daftar_sekarang)
        }

        // 3. Logic Tab MASUK
        btnTabMasuk.setOnClickListener {
            etFullName.text.clear()
            etUsername.text.clear()
            etPassword.text.clear()

            btnTabMasuk.setBackgroundResource(R.drawable.rounded_input)
            btnTabMasuk.setTextColor(ContextCompat.getColor(this, R.color.blue_dark))
            btnTabDaftar.setBackgroundColor(Color.TRANSPARENT)
            btnTabDaftar.setTextColor(ContextCompat.getColor(this, R.color.teks_kedua))

            tvTitle.text = getString(R.string.title_masuk)
            tvSubtitle.text = getString(R.string.subtitle_masuk)
            etFullName.isVisible = false
            loginOptions.isVisible = true
            btnAction.text = getString(R.string.btn_masuk_sekarang)
        }

        // 4. Logic Tombol Utama
        btnAction.setOnClickListener {
            val nameInput = etFullName.text.toString().trim()
            val userInput = etUsername.text.toString().trim()
            val passInput = etPassword.text.toString().trim()

            val sharedPref = getSharedPreferences("UserStorage", MODE_PRIVATE)
            val editor = sharedPref.edit()

            if (etFullName.isVisible) {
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
                    // Update nama jika login dengan akun default
                    if (userInput == "luqman" && sharedPref.getString("saved_name", null) == null) {
                        editor.putString("saved_name", "Luqman")
                        editor.apply()
                    }

                    val name = sharedPref.getString("saved_name", "Luqman")
                    Toast.makeText(this, "Berhasil masuk! Halo $name", Toast.LENGTH_SHORT).show()

                    val intent = Intent(this, DashboardActivity::class.java)
                    startActivity(intent)
                    finish()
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

        // 6. Logic Lupa Kata Sandi (BARU)
        tvForgotPassword.setOnClickListener {
            val builder = AlertDialog.Builder(this)
            builder.setTitle(getString(R.string.title_reset))

            val inputUser = EditText(this)
            inputUser.hint = getString(R.string.hint_username)
            inputUser.setPadding(60, 40, 60, 40)
            builder.setView(inputUser)

            builder.setPositiveButton(getString(R.string.label_cek)) { _, _ ->
                val userTyped = inputUser.text.toString().trim()
                val sharedPref = getSharedPreferences("UserStorage", MODE_PRIVATE)
                val registeredUser = sharedPref.getString("saved_username", "luqman")

                if (userTyped == registeredUser) {
                    showResetPasswordDialog(userTyped)
                } else {
                    Toast.makeText(this, getString(R.string.msg_user_not_found), Toast.LENGTH_SHORT).show()
                }
            }

            builder.setNegativeButton(getString(R.string.label_batal)) { dialog, _ -> dialog.dismiss() }
            builder.show()
        }
    }

    // Fungsi Pendukung: Dialog Update Password (BARU)
    private fun showResetPasswordDialog(username: String) {
        val builder = AlertDialog.Builder(this)
        builder.setTitle(getString(R.string.title_reset) + " ($username)")

        val inputNewPass = EditText(this)
        inputNewPass.hint = getString(R.string.hint_new_pass)
        inputNewPass.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
        inputNewPass.setPadding(60, 40, 60, 40)
        builder.setView(inputNewPass)

        builder.setPositiveButton(getString(R.string.label_simpan)) { _, _ ->
            val newPassword = inputNewPass.text.toString().trim()
            if (newPassword.isNotEmpty()) {
                val sharedPref = getSharedPreferences("UserStorage", MODE_PRIVATE)
                sharedPref.edit {

                    putString("saved_password", newPassword)
                    if (username == "luqman") {
                        putString("saved_username", "luqman")
                        putString("saved_name", "Luqman")
                    }
                }

                Toast.makeText(this, getString(R.string.msg_pass_success), Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Password tidak boleh kosong!", Toast.LENGTH_SHORT).show()
            }
        }

        builder.setNegativeButton(getString(R.string.label_batal)) { dialog, _ -> dialog.dismiss() }
        builder.show()
    }
}