package com.example.practica_05

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivityInicio : AppCompatActivity() {

    private lateinit var mascotaAdapter: MascotaAdapter
    private val mascotas = mutableListOf<Mascota>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_inicio)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)
        mascotaAdapter = MascotaAdapter(mascotas, { mascota, index ->
            mostrarDialogoActualizar(mascota, index)
        }, { mascota, index ->
            mostrarDialogoEliminar(mascota, index) // Diálogo para eliminar
        })

        recyclerView.adapter = mascotaAdapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        val botonAgregar: Button = findViewById(R.id.btnAdd)
        botonAgregar.setOnClickListener { mostrarDialogoAgregar() }
    }

    // Diálogo para agregar una nueva mascota
    private fun mostrarDialogoAgregar() {
        val builder = AlertDialog.Builder(this)
        val inflater = layoutInflater
        val dialogView = inflater.inflate(R.layout.dialog_agregar_mascota, null)
        builder.setView(dialogView)

        val nombreEditText: EditText = dialogView.findViewById(R.id.etNombre)
        val razaEditText: EditText = dialogView.findViewById(R.id.etRaza)
        val edadSpinner: Spinner = dialogView.findViewById(R.id.etEdad)

        // Configura el Spinner con un adaptador de edades
        val edades = (1..20).toList() // Lista de edades de 1 a 20
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, edades)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        edadSpinner.adapter = adapter

        // Configura el botón "Agregar" del diálogo
        builder.setPositiveButton("Agregar") { _, _ ->
            val nombre = nombreEditText.text.toString()
            val raza = razaEditText.text.toString()
            val edad = edadSpinner.selectedItem as Int

            // Crea una nueva Mascota y agrégala al RecyclerView
            val nuevaMascota = Mascota(nombre, raza, edad)
            mascotas.add(nuevaMascota) // Agrega la nueva mascota a la lista
            mascotaAdapter.notifyItemInserted(mascotas.size - 1) // Notifica al adaptador
        }
        builder.setNegativeButton("Cancelar", null)

        val dialog = builder.create()
        dialog.show()
    }

    private fun mostrarDialogoEliminar(mascota: Mascota, index: Int) {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Eliminar Mascota")
        builder.setMessage("¿Estás seguro de que deseas eliminar a ${mascota.Nombre}?")
        builder.setPositiveButton("Eliminar") { _, _ ->
            mascotas.removeAt(index) // Elimina la mascota de la lista
            mascotaAdapter.notifyItemRemoved(index) // Notifica al adaptador
        }
        builder.setNegativeButton("Cancelar", null)

        val dialog = builder.create()
        dialog.show()
    }

    // Diálogo para actualizar una mascota existente
    private fun mostrarDialogoActualizar(mascota: Mascota, index: Int) {
        val builder = AlertDialog.Builder(this)
        val inflater = layoutInflater
        val dialogView = inflater.inflate(R.layout.dialog_agregar_mascota, null)
        builder.setView(dialogView)

        val nombreEditText: EditText = dialogView.findViewById(R.id.etNombre)
        val razaEditText: EditText = dialogView.findViewById(R.id.etRaza)
        val edadSpinner: Spinner = dialogView.findViewById(R.id.etEdad)

        // Rellenar los campos con la información actual de la mascota
        nombreEditText.setText(mascota.Nombre)
        razaEditText.setText(mascota.Raza)
        val edades = (1..20).toList()
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, edades)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        edadSpinner.adapter = adapter
        edadSpinner.setSelection(edades.indexOf(mascota.Edad))

        builder.setPositiveButton("Actualizar") { _, _ ->
            val nombre = nombreEditText.text.toString()
            val raza = razaEditText.text.toString()
            val edad = edadSpinner.selectedItem as Int

            // Actualiza la mascota y notifica al adaptador
            val mascotaActualizada = Mascota(nombre, raza, edad)
            mascotas[index] = mascotaActualizada
            mascotaAdapter.notifyItemChanged(index)
        }
        builder.setNegativeButton("Cancelar", null)

        val dialog = builder.create()
        dialog.show()
    }
}
