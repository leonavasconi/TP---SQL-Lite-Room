package com.example.tp5sqliteroom.view

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.tp5sqliteroom.db.AppDatabase
import com.example.tp5sqliteroom.model.Curso
import com.example.tp5sqliteroom.model.Usuario
import com.example.tp5sqliteroom.repository.AppRepository

class ProfileViewModel(application: Application) : AndroidViewModel(application) {

    private val repositorio: AppRepository

    private val _usuario = MutableLiveData<Usuario?>()
    val usuario: LiveData<Usuario?> = _usuario

    private val _curso = MutableLiveData<Curso?>()
    val curso: LiveData<Curso?> = _curso

    init {
        val usuarioDao = AppDatabase.getInstance(application).usuarioDao()
        val cursoDao = AppDatabase.getInstance(application).cursoDao()
        repositorio = AppRepository(usuarioDao, cursoDao)
    }

    suspend fun carregarDados(usuarioId: Int) {
        _usuario.postValue(repositorio.getUsuarioPorId(usuarioId))
        _curso.postValue(repositorio.getCursoPorUsuarioId(usuarioId))
    }

    suspend fun atualizarUsuario(usuario: Usuario) {
        repositorio.atualizarUsuario(usuario)
    }

    suspend fun atualizarCurso(curso: Curso) {
        repositorio.inserirOuAtualizarCurso(curso)
    }
}
