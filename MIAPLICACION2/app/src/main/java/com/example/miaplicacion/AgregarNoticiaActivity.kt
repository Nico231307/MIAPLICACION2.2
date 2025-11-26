package com.example.miaplicacion

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import com.google.firebase.firestore.FirebaseFirestore
import java.util.Date

class AgregarNoticiaActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar_noticia)

        db = FirebaseFirestore.getInstance()

        val buttonGuardarNoticia = findViewById<Button>(R.id.buttonGuardarNoticia)
        val buttonVolver = findViewById<Button>(R.id.buttonVolver)
        val editTextTitulo = findViewById<EditText>(R.id.editTextTitulo)
        val editTextResumen = findViewById<EditText>(R.id.editTextResumen)
        val editTextAutor = findViewById<EditText>(R.id.editTextAutor)
        val editTextContenido = findViewById<EditText>(R.id.editTextContenido)

        buttonVolver.setOnClickListener {
            finish()
        }

        buttonGuardarNoticia.setOnClickListener {
            val titulo = editTextTitulo.text.toString().trim()
            val resumen = editTextResumen.text.toString().trim()
            val autor = editTextAutor.text.toString().trim()
            val contenido = editTextContenido.text.toString().trim()

            if (titulo.isNotEmpty() && resumen.isNotEmpty() && autor.isNotEmpty() && contenido.isNotEmpty()) {
                val noticia = Noticia(titulo, resumen, contenido, autor, Date())
                db.collection("noticias")
                    .add(noticia)
                    .addOnSuccessListener {
                        AlertDialog.Builder(this)
                            .setTitle("Éxito")
                            .setMessage("Noticia guardada correctamente")
                            .setPositiveButton("Aceptar") { _, _ ->
                                finish()
                            }
                            .show()
                    }
                    .addOnFailureListener { e ->
                        Log.e("Firestore", "Error al guardar noticia", e)
                        AlertDialog.Builder(this)
                            .setTitle("Error")
                            .setMessage("No se pudo guardar la noticia: ${e.message}")
                            .setPositiveButton("Aceptar", null)
                            .show()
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