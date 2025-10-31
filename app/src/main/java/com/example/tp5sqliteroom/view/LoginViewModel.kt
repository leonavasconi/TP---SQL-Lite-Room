package com.example.tp5sqliteroom.view

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.tp5sqliteroom.db.AppDatabase
import com.example.tp5sqliteroom.model.Usuario
import com.example.tp5sqliteroom.repository.AppRepository

class LoginViewModel(application: Application) : AndroidViewModel(application) {

    private val repositorio: AppRepository

    init {
        val usuarioDao = AppDatabase.getInstance(application).usuarioDao()
        val cursoDao = AppDatabase.getInstance(application).cursoDao()
        repositorio = AppRepository(usuarioDao, cursoDao)
    }

    suspend fun login(email: String, senha: String): Usuario? {
        val usuario = repositorio.getUsuarioPorEmail(email)
        if (usuario != null && usuario.senha == senha) {
            return usuario
        }
        return null
    }
}
