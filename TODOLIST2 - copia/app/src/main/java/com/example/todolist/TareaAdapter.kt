fun editarTarea(tarea: Tarea, nuevoTitulo: String, nuevaDescripcion: String) {
    if (nuevoTitulo.isBlank()) return

    val tareaActualizada = tarea.copy(
        titulo = nuevoTitulo,
        descripcion = nuevaDescripcion
    )

    onEditarClick(tareaActualizada)
}