package com.example.todolist

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class MenuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        val btnMenuInicio = findViewById<LinearLayout>(R.id.btnMenuInicio)
        val btnMenuTareas = findViewById<LinearLayout>(R.id.btnMenuTareas)
        val btnMenuAgregar = findViewById<LinearLayout>(R.id.btnMenuAgregar)
        val btnMenuCategorias = findViewById<LinearLayout>(R.id.btnMenuCategorias)
        val btnMenuConfig = findViewById<LinearLayout>(R.id.btnMenuConfig)
        val btnMenuLogout = findViewById<LinearLayout>(R.id.btnMenuLogout)

        btnMenuInicio?.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        btnMenuTareas?.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish()
        }

        btnMenuAgregar?.setOnClickListener {
            val intent = Intent(this, AgregarTareaActivity::class.java)
            startActivity(intent)
        }

        btnMenuCategorias?.setOnClickListener {
        }

        btnMenuConfig?.setOnClickListener {
            val intent = Intent(this, ConfiguracionActivity::class.java)
            startActivity(intent)
        }

        btnMenuLogout?.setOnClickListener {
            finishAffinity()
        }
    }
}