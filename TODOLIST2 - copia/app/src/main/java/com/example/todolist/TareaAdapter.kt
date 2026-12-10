private fun confirmarEliminacion(tarea: Tarea) {
    AlertDialog.Builder(context)
        .setTitle("Eliminar tarea")
        .setMessage("¿Deseas eliminar ${tarea.titulo}?")
        .setPositiveButton("Eliminar") { _, _ ->
            onEliminarClick(tarea)

            Toast.makeText(
                context,
                "Tarea eliminada",
                Toast.LENGTH_SHORT
            ).show()
        }
        .setNegativeButton("Cancelar", null)
        .show()
}