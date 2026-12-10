private fun crearTarea(
    titulo: String,
    descripcion: String,
    fecha: String
) {
    if (titulo.isBlank()) {
        Toast.makeText(
            this,
            "Debes ingresar un título",
            Toast.LENGTH_SHORT
        ).show()
        return
    }

    val nuevaTarea = Tarea(
        titulo = titulo,
        descripcion = descripcion,
        fecha = fecha,
        completada = false
    )

    lifecycleScope.launch {
        database.tareaDao().insertarTarea(nuevaTarea)

        Toast.makeText(
            this@MainActivity,
            "Tarea creada correctamente",
            Toast.LENGTH_SHORT
        ).show()
    }
}