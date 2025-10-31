package com.example.tp5sqliteroom.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "cursos",
    indices = [Index(value = ["usuarioId"])],
    foreignKeys = [
        ForeignKey(
            entity = Usuario::class,
            parentColumns = ["id"],
            childColumns = ["usuarioId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Curso(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    var usuarioId: Int,
    val nome: String
)
