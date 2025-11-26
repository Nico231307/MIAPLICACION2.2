package com.example.miaplicacion

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import com.google.firebase.auth.FirebaseAuth

class RegistrarCuentaActivity : AppCompatActivity() {

    private lateinit var firebaseAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activityregistrarcuenta)

        firebaseAuth = FirebaseAuth.getInstance()

        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)

        btnRegistrar.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (email.isNotEmpty() && password.isNotEmpty()) {
                firebaseAuth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(this) {
                        if (it.isSuccessful) {
                            AlertDialog.Builder(this)
                                .setTitle("Registro Exitoso")
                                .setMessage("¡Su cuenta ha sido creada!")
                                .setPositiveButton("Aceptar") { _, _ ->
                                    finish()
                                }
                                .show()
                        } else {
                            val errorMessage = it.exception?.message ?: "Error desconocido."
                            Log.e("Registro", "Error en el registro: $errorMessage")
                            AlertDialog.Builder(this)
                                .setTitle("Error")
                                .setMessage("Error en el registro: $errorMessage")
                                .setPositiveButton("Aceptar", null)
                                .show()
                        }
                    }
            } else {
                AlertDialog.Builder(this)
                    .setTitle("Error")
                    .setMessage("Por favor, complete todos los campos")
                    .setPositiveButton("Aceptar", null)
                    .show()
            }
        }
    }
}