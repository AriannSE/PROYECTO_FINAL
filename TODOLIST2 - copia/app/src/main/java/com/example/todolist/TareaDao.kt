package com.example.todolist

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface TareaDao {

    @Insert
    suspend fun insertarTarea(tarea: Tarea)

    @Query("SELECT * FROM tareas")
    suspend fun obtenerTodasLasTareas(): List<Tarea>

    @Query("SELECT * FROM tareas WHERE titulo LIKE '%' || :busqueda || '%' OR categoria LIKE '%' || :busqueda || '%'")
    suspend fun buscarTareas(busqueda: String): List<Tarea>

    @Update
    suspend fun actualizarTarea(tarea: Tarea)

    @Delete
    suspend fun eliminarTarea(tarea: Tarea)
}