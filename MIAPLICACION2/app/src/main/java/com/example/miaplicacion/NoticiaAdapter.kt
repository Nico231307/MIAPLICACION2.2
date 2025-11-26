package com.example.miaplicacion

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.util.Date

class NoticiaAdapter(private val noticias: List<Noticia>) : RecyclerView.Adapter<NoticiaAdapter.NoticiaViewHolder>() {

    class NoticiaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titulo: TextView = itemView.findViewById(R.id.textViewTituloItem)
        val resumen: TextView = itemView.findViewById(R.id.textViewResumenItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoticiaViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.item_noticia, parent, false)
        return NoticiaViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: NoticiaViewHolder, position: Int) {
        val noticiaActual = noticias[position]
        holder.titulo.text = noticiaActual.titulo
        holder.resumen.text = noticiaActual.resumen

        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, VerNoticiaActivity::class.java)
            intent.putExtra("titulo", noticiaActual.titulo)
            intent.putExtra("contenido", noticiaActual.contenido)
            intent.putExtra("autor", noticiaActual.autor)
            intent.putExtra("fecha", noticiaActual.fecha.time)
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount() = noticias.size
}