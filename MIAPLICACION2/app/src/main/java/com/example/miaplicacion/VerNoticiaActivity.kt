package com.example.miaplicacion

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class VerNoticiaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ver_noticia)

        val titulo = intent.getStringExtra("titulo")
        val contenido = intent.getStringExtra("contenido")
        val autor = intent.getStringExtra("autor")
        val fechaMillis = intent.getLongExtra("fecha", 0)

        val textViewTitulo = findViewById<TextView>(R.id.textViewTitulo)
        val textViewContenido = findViewById<TextView>(R.id.textViewContenido)
        val textViewAutor = findViewById<TextView>(R.id.textViewAutor)
        val textViewFecha = findViewById<TextView>(R.id.textViewFecha)

        textViewTitulo.text = titulo
        textViewContenido.text = contenido
        textViewAutor.text = autor

        if (fechaMillis != 0L) {
            val fecha = Date(fechaMillis)
            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            textViewFecha.text = sdf.format(fecha)
        }
    }
}