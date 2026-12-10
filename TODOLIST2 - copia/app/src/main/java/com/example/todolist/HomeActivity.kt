package com.example.todolist

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HomeActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var tareaAdapter: TareaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        recyclerView = findViewById(R.id.rvTareas)
        recyclerView.layoutManager = LinearLayoutManager(this)

        tareaAdapter = TareaAdapter(emptyList()) { tareaSeleccionada ->
            mostrarOpcionesTarea(tareaSeleccionada)
        }
        recyclerView.adapter = tareaAdapter

        val btnAddTask = findViewById<MaterialButton>(R.id.btnAddtask)
        btnAddTask.setOnClickListener {
            startActivity(Intent(this, AgregarTareaActivity::class.java))
        }

        val btnMenu = findViewById<ImageView>(R.id.btnMenu)
        btnMenu?.setOnClickListener {
            val opciones = arrayOf("Ver Perfil", "Acerca de", "Cerrar sesión")
            AlertDialog.Builder(this)
                .setTitle("Menú")
                .setItems(opciones) { _, cual ->
                    when (cual) {
                        0 -> {
                            startActivity(Intent(this, ConfiguracionActivity::class.java))
                        }
                        1 -> {
                            AlertDialog.Builder(this)
                                .setTitle("Acerca de")
                                .setMessage("Aplicación ToDo List - UTNA")
                                .setPositiveButton("Aceptar", null)
                                .show()
                        }
                        2 -> {
                            val intent = Intent(this, MainActivity::class.java)
                            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                            startActivity(intent)
                            finish()
                        }
                    }
                }
                .show()
        }

        setupBottomNavigation()
    }

    private fun mostrarOpcionesTarea(tarea: Tarea) {
        val opciones = arrayOf("Editar", "Eliminar")
        AlertDialog.Builder(this)
            .setTitle(tarea.titulo)
            .setItems(opciones) { _, cual ->
                when (cual) {
                    0 -> mostrarDialogoEditar(tarea)
                    1 -> eliminarTarea(tarea)
                }
            }
            .show()
    }

    private fun mostrarDialogoEditar(tarea: Tarea) {
        val input = EditText(this)
        input.setText(tarea.titulo)
        AlertDialog.Builder(this)
            .setTitle("Editar tarea")
            .setView(input)
            .setPositiveButton("Guardar") { _, _ ->
                val nuevoTitulo = input.text.toString()
                if (nuevoTitulo.isNotEmpty()) {
                    tarea.titulo = nuevoTitulo
                    actualizarTarea(tarea)
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun actualizarTarea(tarea: Tarea) {
        lifecycleScope.launch(Dispatchers.IO) {
            val tareaDao = AppDatabase.obtenerInstancia(this@HomeActivity).tareaDao()
            tareaDao.actualizarTarea(tarea)
            val listaActualizada = tareaDao.obtenerTodasLasTareas()
            withContext(Dispatchers.Main) {
                tareaAdapter.actualizarLista(listaActualizada)
            }
        }
    }

    private fun eliminarTarea(tarea: Tarea) {
        lifecycleScope.launch(Dispatchers.IO) {
            val tareaDao = AppDatabase.obtenerInstancia(this@HomeActivity).tareaDao()
            tareaDao.eliminarTarea(tarea)
            val listaActualizada = tareaDao.obtenerTodasLasTareas()
            withContext(Dispatchers.Main) {
                tareaAdapter.actualizarLista(listaActualizada)
            }
        }
    }

    private fun setupBottomNavigation() {
        val navInicio = findViewById<LinearLayout>(R.id.navInicio)
        val navTareas = findViewById<LinearLayout>(R.id.navTareas)
        val navConfiguracion = findViewById<LinearLayout>(R.id.navConfiguracion)

        navInicio?.setOnClickListener {
        }

        navTareas?.setOnClickListener {
        }

        navConfiguracion?.setOnClickListener {
            startActivity(Intent(this, ConfiguracionActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        cargarTareas()
    }

    private fun cargarTareas() {
        lifecycleScope.launch(Dispatchers.IO) {
            val tareaDao = AppDatabase.obtenerInstancia(this@HomeActivity).tareaDao()
            val listaTareas = tareaDao.obtenerTodasLasTareas()

            withContext(Dispatchers.Main) {
                tareaAdapter.actualizarLista(listaTareas)
            }
        }
    }
}