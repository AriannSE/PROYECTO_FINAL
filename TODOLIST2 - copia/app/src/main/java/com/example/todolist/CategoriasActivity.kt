package com.example.todolist

import android.graphics.Color
import android.os.Bundle
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

class CategoriasActivity : AppCompatActivity() {

    private var categoriaSeleccionada = "Escuela"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_categorias)

        val btnBack = findViewById<MaterialCardView>(R.id.btnBackCat)
        val btnAceptar = findViewById<MaterialButton>(R.id.btnAceptarCat)

        val cardEscuela = findViewById<MaterialCardView>(R.id.cardEscuela)
        val cardTrabajo = findViewById<MaterialCardView>(R.id.cardTrabajo)
        val cardPersonal = findViewById<MaterialCardView>(R.id.cardPersonal)
        val cardOtros = findViewById<MaterialCardView>(R.id.cardOtros)

        val rbEscuela = findViewById<RadioButton>(R.id.rbEscuela)
        val rbTrabajo = findViewById<RadioButton>(R.id.rbTrabajo)
        val rbPersonal = findViewById<RadioButton>(R.id.rbPersonal)
        val rbOtros = findViewById<RadioButton>(R.id.rbOtros)

        val cards = listOf(cardEscuela, cardTrabajo, cardPersonal, cardOtros)
        val radios = listOf(rbEscuela, rbTrabajo, rbPersonal, rbOtros)

        fun seleccionar(indice: Int, nombre: String) {
            categoriaSeleccionada = nombre
            for (i in cards.indices) {
                val esSeleccionada = (i == indice)
                radios[i].isChecked = esSeleccionada
                if (esSeleccionada) {
                    cards[i].setCardBackgroundColor(Color.parseColor("#F5F3FF"))
                    cards[i].strokeColor = Color.parseColor("#7C4DFF")
                    cards[i].strokeWidth = 5
                } else {
                    cards[i].setCardBackgroundColor(Color.parseColor("#FFFFFF"))
                    cards[i].strokeColor = Color.parseColor("#EAEAEA")
                    cards[i].strokeWidth = 2
                }
            }
        }

        cardEscuela.setOnClickListener { seleccionar(0, "Escuela") }
        cardTrabajo.setOnClickListener { seleccionar(1, "Trabajo") }
        cardPersonal.setOnClickListener { seleccionar(2, "Personal") }
        cardOtros.setOnClickListener { seleccionar(3, "Otros") }

        btnBack.setOnClickListener {
            finish()
        }

        btnAceptar.setOnClickListener {
            Toast.makeText(this, "Categoría: $categoriaSeleccionada", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}