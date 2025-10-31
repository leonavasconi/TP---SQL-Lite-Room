package com.example.tp5sqliteroom.view

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.tp5sqliteroom.db.AppDatabase
import com.example.tp5sqliteroom.model.Curso
import com.example.tp5sqliteroom.model.Usuario
import com.example.tp5sqliteroom.repository.AppRepository

class RegisterViewModel(application: Application) : AndroidViewModel(application) {

    private val repositorio: AppRepository

    init {
        val usuarioDao = AppDatabase.getInstance(application).usuarioDao()
        val cursoDao = AppDatabase.getInstance(application).cursoDao()
        repositorio = AppRepository(usuarioDao, cursoDao)
    }

    suspend fun registrar(usuario: Usuario, curso: Curso) {
        repositorio.registrarUsuarioECurso(usuario, curso)
    }
}
