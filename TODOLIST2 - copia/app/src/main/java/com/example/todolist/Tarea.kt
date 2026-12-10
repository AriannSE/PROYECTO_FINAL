package com.example.todolist

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tareas")
data class Tarea(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    var titulo: String,
    var descripcion: String,
    var estado: String,
    var prioridad: String,
    var categoria: String
)