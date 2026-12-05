package com.example.migym

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class EjercicioAdapter(
    private val listaEjercicios: MutableList<Ejercicio>,
    private val onItemClick: (Ejercicio) -> Unit,
    private val onIncrementClick: (Ejercicio, Int) -> Unit
) : RecyclerView.Adapter<EjercicioAdapter.EjercicioViewHolder>() {

    class EjercicioViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtNombre: TextView = itemView.findViewById(R.id.txtNombreEjercicio)
        val txtInfo: TextView = itemView.findViewById(R.id.txtInfoEjercicio)
        val btnAccion: Button = itemView.findViewById(R.id.btnAccionEjercicio)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EjercicioViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_ejercicio, parent, false)
        return EjercicioViewHolder(view)
    }

    override fun onBindViewHolder(holder: EjercicioViewHolder, position: Int) {
        val ejercicio = listaEjercicios[position]
        holder.txtNombre.text = ejercicio.nombre
        holder.txtInfo.text = "${ejercicio.grupo} • ${ejercicio.series} series"
        holder.btnAccion.text = "+1 Serie"

        // La fila completa se programa con setOnClickListener
        holder.itemView.setOnClickListener {
            onItemClick(ejercicio)
        }

        // El boton de la fila se programa con setOnClickListener
        holder.btnAccion.setOnClickListener {
            ejercicio.series += 1
            holder.txtInfo.text = "${ejercicio.grupo} • ${ejercicio.series} series"
            onIncrementClick(ejercicio, position)
        }
    }

    override fun getItemCount(): Int = listaEjercicios.size
}
