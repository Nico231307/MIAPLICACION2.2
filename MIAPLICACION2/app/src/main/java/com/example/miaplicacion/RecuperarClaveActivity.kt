
package com.example.miaplicacion

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import com.google.firebase.auth.FirebaseAuth

class RecuperarClaveActivity : AppCompatActivity() {

    private lateinit var firebaseAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recuperar_clave)

        firebaseAuth = FirebaseAuth.getInstance()

        val btnRecuperar = findViewById<Button>(R.id.btnRecuperar)
        val etEmail = findViewById<EditText>(R.id.etEmail)

        btnRecuperar.setOnClickListener {
            val email = etEmail.text.toString()
            if (email.isNotEmpty()) {
                firebaseAuth.sendPasswordResetEmail(email)
                    .addOnCompleteListener {
                        if (it.isSuccessful) {
                            AlertDialog.Builder(this)
                                .setTitle("Correo Enviado")
                                .setMessage("Se ha enviado un correo para recuperar su clave.")
                                .setPositiveButton("Aceptar") { _, _ ->
                                    finish()
                                }
                                .show()
                        } else {
                            AlertDialog.Builder(this)
                                .setTitle("Error")
                                .setMessage("No se pudo enviar el correo de recuperación: ${it.exception?.message}")
                                .setPositiveButton("Aceptar", null)
                                .show()
                        }
                    }
            }
        }
    }
}
