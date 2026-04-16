package com.example.ejemplo_funcionesambito.modelo
enum class TipoUsuario{NORMAL,ADMINISTRADOR}
data class Usuario(var login:String,var password:String,var tipo_usuario: TipoUsuario)
