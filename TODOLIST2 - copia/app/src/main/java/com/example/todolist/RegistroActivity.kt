package com.example.todolist

import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class RegistroActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        val etName = findViewById<EditText>(R.id.etName)
        val etRegEmail = findViewById<EditText>(R.id.etRegEmail)
        val etRegPassword = findViewById<EditText>(R.id.etRegPassword)
        val btnConfirmRegister = findViewById<MaterialButton>(R.id.btnConfirmRegister)

        btnConfirmRegister.setOnClickListener {
            val nombre = etName.text.toString().trim()
            val correo = etRegEmail.text.toString().trim()
            val password = etRegPassword.text.toString().trim()

            if (nombre.isEmpty() || correo.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch(Dispatchers.IO) {
                val usuarioDao = AppDatabase.obtenerInstancia(this@RegistroActivity).usuarioDao()
                val nuevoUsuario = Usuario(0, nombre, correo, password)

                usuarioDao.insertarUsuario(nuevoUsuario)

                withContext(Dispatchers.Main) {
                    Toast.makeText(this@RegistroActivity, "Cuenta creada con éxito", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }
    }
}