package com.example.proyectopmversiones.activities

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.proyectopmversiones.R

class LoginActivity : AppCompatActivity() {

    private lateinit var etUsuario: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var btnRegistro: Button

    // Credenciales iniciales para v1.0
    private var usuarioValido = "admin"
    private var passwordValida = "1234"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        etUsuario = findViewById(R.id.etUsuario)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        btnRegistro = findViewById(R.id.btnRegistro)

        btnLogin.setOnClickListener { iniciarLogin() }
        btnRegistro.setOnClickListener { mostrarDialogoRegistro() }
    }

    private fun iniciarLogin() {
        if (isLogeado()) {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        } else {
            Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show()
        }
    }

    private fun isLogeado(): Boolean {
        val user = etUsuario.text.toString().trim()
        val pass = etPassword.text.toString().trim()
        return user == usuarioValido && pass == passwordValida
    }

    private fun mostrarDialogoRegistro() {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_registro, null)
        val etRegUser = dialogView.findViewById<EditText>(R.id.etRegUsuario)
        val etRegPass = dialogView.findViewById<EditText>(R.id.etRegPassword)

        AlertDialog.Builder(this)
            .setTitle("Registro de Usuario")
            .setView(dialogView)
            .setPositiveButton("Registrar") { _, _ ->
                val nuevoUser = etRegUser.text.toString().trim()
                val nuevaPass = etRegPass.text.toString().trim()

                if (nuevoUser.isNotEmpty() && nuevaPass.isNotEmpty()) {
                    usuarioValido = nuevoUser
                    passwordValida = nuevaPass
                    Toast.makeText(this, "Usuario registrado: $nuevoUser", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Rellena todos los campos", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}