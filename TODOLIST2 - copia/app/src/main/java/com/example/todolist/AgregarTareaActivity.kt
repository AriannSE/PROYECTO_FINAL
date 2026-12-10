package com.example.todolist

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AgregarTareaActivity : AppCompatActivity() {

    private var prioridadSeleccionada = "Media"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar_tarea)

        val etTaskName = findViewById<EditText>(R.id.etTaskName)
        val etTaskDesc = findViewById<EditText>(R.id.etTaskDesc)
        val spinnerCategory = findViewById<Spinner>(R.id.spinnerCategory)
        val btnSaveTask = findViewById<MaterialButton>(R.id.btnSaveTask)

        val btnAlta = findViewById<MaterialButton>(R.id.btnPriorityAlta)
        val btnMedia = findViewById<MaterialButton>(R.id.btnPriorityMedia)
        val btnBaja = findViewById<MaterialButton>(R.id.btnPriorityBaja)

        btnAlta?.setOnClickListener { prioridadSeleccionada = "Alta" }
        btnMedia?.setOnClickListener { prioridadSeleccionada = "Media" }
        btnBaja?.setOnClickListener { prioridadSeleccionada = "Baja" }

        val categorias = listOf("General", "Trabajo", "Estudio", "Personal")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categorias)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCategory?.adapter = adapter

        btnSaveTask.setOnClickListener {
            val titulo = etTaskName.text.toString().trim()
            val descripcion = etTaskDesc.text.toString().trim()
            val categoria = spinnerCategory?.selectedItem?.toString() ?: "General"

            if (titulo.isEmpty()) {
                etTaskName.error = "El título es obligatorio"
                Toast.makeText(this, "Por favor ingresa un título para la tarea", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch(Dispatchers.IO) {
                val nuevaTarea = Tarea(
                    titulo = titulo,
                    descripcion = descripcion,
                    estado = "Pendiente",
                    prioridad = prioridadSeleccionada,
                    categoria = categoria
                )

                AppDatabase.obtenerInstancia(this@AgregarTareaActivity).tareaDao().insertarTarea(nuevaTarea)

                runOnUiThread {
                    Toast.makeText(this@AgregarTareaActivity, "Tarea guardada con éxito", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }
    }
}