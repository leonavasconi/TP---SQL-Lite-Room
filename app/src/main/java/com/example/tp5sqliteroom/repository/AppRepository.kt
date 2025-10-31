package com.example.tp5sqliteroom.repository

import androidx.room.Transaction
import com.example.tp5sqliteroom.dao.CursoDao
import com.example.tp5sqliteroom.dao.UsuarioDao
import com.example.tp5sqliteroom.model.Curso
import com.example.tp5sqliteroom.model.Usuario

class AppRepository(private val usuarioDao: UsuarioDao, private val cursoDao: CursoDao) {

    @Transaction
    suspend fun registrarUsuarioECurso(usuario: Usuario, curso: Curso) {
        val usuarioId = usuarioDao.registrarUsuario(usuario)
        curso.usuarioId = usuarioId.toInt()
        cursoDao.inserirOuAtualizarCurso(curso)
    }

    suspend fun getUsuarioPorEmail(email: String): Usuario? {
        return usuarioDao.getUsuarioPorEmail(email)
    }

    suspend fun getUsuarioPorId(id: Int): Usuario? {
        return usuarioDao.getUsuarioPorId(id)
    }

    suspend fun atualizarUsuario(usuario: Usuario) {
        usuarioDao.atualizarUsuario(usuario)
    }

    suspend fun inserirOuAtualizarCurso(curso: Curso) {
        cursoDao.inserirOuAtualizarCurso(curso)
    }

    suspend fun getCursoPorUsuarioId(usuarioId: Int): Curso? {
        return cursoDao.getCursoPorUsuarioId(usuarioId)
    }
}
