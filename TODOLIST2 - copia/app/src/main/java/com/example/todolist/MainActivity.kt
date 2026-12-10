private fun crearTarea(
    titulo: String,
    descripcion: String,
    fecha: String
) {
    if (titulo.isBlank()) {
        Toast.makeText(this, "Ingresa un título", Toast.LENGTH_SHORT).show()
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

private fun mostrarEstadisticas() {
    lifecycleScope.launch {
        val tareas = database.tareaDao().obtenerTodas()

        val total = tareas.size
        val completadas = tareas.count { it.completada }
        val pendientes = tareas.count { !it.completada }

        val porcentaje = if (total > 0) {
            (completadas * 100) / total
        } else {
            0
        }

        tvEstadisticas.text = """
            Total: $total
            Completadas: $completadas
            Pendientes: $pendientes
            Progreso: $porcentaje%
        """.trimIndent()
    }
}