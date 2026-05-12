package com.example.ejemplo_funcionesambito.modelo

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class UsuarioViewModel: ViewModel() {

    private val _usuarios=mutableStateListOf<Usuario>()
    public val usuarios:List<Usuario>
        get() {
            return _usuarios
        }


    fun añadir_usuario( u:Usuario)
    {
        _usuarios.add(u)
    }



}