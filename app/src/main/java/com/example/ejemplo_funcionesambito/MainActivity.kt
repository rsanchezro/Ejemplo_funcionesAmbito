package com.example.ejemplo_funcionesambito

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ejemplo_funcionesambito.modelo.TipoUsuario
import com.example.ejemplo_funcionesambito.ui.theme.Ejemplo_funcionesAmbitoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ejemplo_funcionesAmbitoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PantallaPrincipal(Modifier.padding(innerPadding))

                }
            }
        }
    }
}

@Composable
fun PantallaPrincipal(modificador: Modifier)
{   var login by remember{mutableStateOf("")}
    var pass by remember { mutableStateOf("") }
    Column(modifier = modificador.fillMaxSize().padding(top = 32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        //Login
       TextField(
           value = login,
           onValueChange = {login=it}
           )
        Spacer(modifier = Modifier.padding(top=32.dp))
        //Password
        TextField(
            value = pass,
            onValueChange = {pass=it}
        )
        Spacer(modifier = Modifier.padding(top=32.dp))
        MiExposedDropDownMenuBox()
        Spacer(modifier = Modifier.padding(top=64.dp))

    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MiExposedDropDownMenuBox(modificador: Modifier= Modifier)
{
    var menu_expandido by remember { mutableStateOf(false) }
    var valor_seleccionado by remember { mutableStateOf(TipoUsuario.NORMAL) }
    ExposedDropdownMenuBox(
        expanded = menu_expandido,
        onExpandedChange = {menu_expandido=!menu_expandido},

    ) {
        //Como contenido tiene un TextField no editable
        TextField(
            value = valor_seleccionado.name,
            readOnly = true,//No voy a permitir introducir nada
            onValueChange = {},
            label = { },
            //Esto es necesario para que se ancle el menu al TextField, si no se pone no aparece el menu
            //El primer parametro de menuAnchor es el tipo de menu, existen 3 tipos
            modifier = Modifier.menuAnchor(type = ExposedDropdownMenuAnchorType.PrimaryNotEditable, enabled = true),
            //Icono que se muestra al final del TextField, es un composable
            trailingIcon ={
                //Función composable que muestra un icono diferente (flecha) en función del valor
                // que se le pasa, presenta una flecha hacia abajo o hacia arriba
                ExposedDropdownMenuDefaults.TrailingIcon(menu_expandido)
            }
        )

        DropdownMenu(
            expanded = menu_expandido,
            onDismissRequest = {
                menu_expandido = false
            }, //Cuando se cierra el menu lo que quiero hacer
        )
        {
            //Muestro las opciones de menu
            TipoUsuario.values().forEach {
                DropdownMenuItem(
                    text= {

                            Text(it.name) },
                    onClick = {
                        valor_seleccionado=it
                        menu_expandido=false
                    }
                    )
            }


        }
    }
}



