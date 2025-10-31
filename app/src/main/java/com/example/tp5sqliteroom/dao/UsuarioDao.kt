package com.example.tp5sqliteroom.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.tp5sqliteroom.model.Usuario

@Dao
interface UsuarioDao {
    @Insert
    suspend fun registrarUsuario(usuario: Usuario): Long

    @Query("SELECT * FROM usuarios WHERE email = :email")
    suspend fun getUsuarioPorEmail(email: String): Usuario?

    @Query("SELECT * FROM usuarios WHERE id = :id")
    suspend fun getUsuarioPorId(id: Int): Usuario?

    @Update
    suspend fun atualizarUsuario(usuario: Usuario)
}
