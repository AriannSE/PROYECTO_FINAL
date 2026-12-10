package com.example.todolist

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class ConfiguracionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_configuracion)

        val layoutAcercaDe = findViewById<LinearLayout>(R.id.layoutAcercaDe)
        val layoutCerrarSesion = findViewById<LinearLayout>(R.id.layoutCerrarSesion)

        layoutAcercaDe?.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Acerca de")
                .setMessage("Aplicación ToDo List desarrollada para la UTNA.\nGestión completa de tareas con Room y Kotlin.")
                .setPositiveButton("Aceptar", null)
                .show()
        }

        layoutCerrarSesion?.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Cerrar sesión")
                .setMessage("¿Estás seguro de que deseas salir?")
                .setPositiveButton("Sí") { _, _ ->
                    val intent = Intent(this, MainActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                }
                .setNegativeButton("Cancelar", null)
                .show()
        }
    }
}