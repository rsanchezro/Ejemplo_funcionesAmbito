package com.example.ejemplo_funcionesambito.modelo

import androidx.compose.runtime.mutableStateListOf

class Usuarios {
    companion object {
        var lista_usuarios= mutableStateListOf<Usuario>()
    }
}