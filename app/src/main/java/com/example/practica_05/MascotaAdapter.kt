package com.example.practica_05

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView


class MascotaAdapter(
    private val mascotas: MutableList<Mascota>,
    private val onMascotaClick: (Mascota, Int) -> Unit, // Nuevo parámetro para manejar clics
    private val onMascotaLongClick: (Mascota, Int) -> Unit // Nuevo parámetro para manejar clics
) : RecyclerView.Adapter<MascotaAdapter.MascotaViewHolder>() {

    inner class MascotaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(mascota: Mascota) {
            itemView.findViewById<TextView>(R.id.nombreTextView).text = mascota.Nombre // Cambia esto a R.id.nombreTextView
            itemView.findViewById<TextView>(R.id.razaTextView).text = mascota.Raza
            itemView.findViewById<TextView>(R.id.edadTextView).text = mascota.Edad.toString()

            itemView.setOnClickListener {
                onMascotaClick(mascota, adapterPosition)
            }

            itemView.setOnLongClickListener {
                onMascotaLongClick(mascota, adapterPosition) // Llamada al manejador de clics largos
                true // Indica que el evento se manejó
            }
        }
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MascotaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_mascota, parent, false)
        return MascotaViewHolder(view)
    }

    override fun onBindViewHolder(holder: MascotaViewHolder, position: Int) {
        holder.bind(mascotas[position])
    }

    override fun getItemCount(): Int = mascotas.size

    fun actualizarMascota(index: Int, nuevaMascota: Mascota) {
        mascotas[index] = nuevaMascota
        notifyItemChanged(index)
    }
}
