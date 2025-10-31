package com.example.tp5sqliteroom.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.tp5sqliteroom.model.Curso

@Dao
interface CursoDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserirOuAtualizarCurso(curso: Curso)

    @Query("SELECT * FROM cursos WHERE usuarioId = :usuarioId")
    suspend fun getCursoPorUsuarioId(usuarioId: Int): Curso?

    @Update
    suspend fun atualizarCurso(curso: Curso)
}
