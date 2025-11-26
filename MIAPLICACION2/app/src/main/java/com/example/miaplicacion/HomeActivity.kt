package com.example.miaplicacion

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class HomeActivity : AppCompatActivity() {

    private lateinit var db: FirebaseFirestore
    private lateinit var firebaseAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        db = FirebaseFirestore.getInstance()
        firebaseAuth = FirebaseAuth.getInstance()

        val recyclerViewNoticias = findViewById<RecyclerView>(R.id.recyclerViewNoticias)
        recyclerViewNoticias.layoutManager = LinearLayoutManager(this)

        val buttonAgregarNoticia = findViewById<Button>(R.id.buttonAgregarNoticia)
        buttonAgregarNoticia.setOnClickListener {
            startActivity(Intent(this, AgregarNoticiaActivity::class.java))
        }

        val buttonCerrarSesion = findViewById<Button>(R.id.buttonCerrarSesion)
        buttonCerrarSesion.setOnClickListener {
            firebaseAuth.signOut()
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }

        db.collection("noticias")
            .get()
            .addOnSuccessListener { result ->
                val noticias = result.toObjects(Noticia::class.java)
                recyclerViewNoticias.adapter = NoticiaAdapter(noticias)
            }
            .addOnFailureListener { exception ->
                Log.w("HomeActivity", "Error getting documents.", exception)
            }
    }
}