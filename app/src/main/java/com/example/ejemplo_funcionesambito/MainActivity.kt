package com.example.ejemplo_funcionesambito

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ejemplo_funcionesambito.modelo.TipoUsuario
import com.example.ejemplo_funcionesambito.modelo.Usuario
import com.example.ejemplo_funcionesambito.modelo.UsuarioViewModel
import com.example.ejemplo_funcionesambito.modelo.Usuarios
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

//State Hosting
fun habilitar_boton(c1:String,c2:String,h:(Boolean)->Unit)
{
    h(false)
    c1.takeIf {it.isNotBlank() }?.let {
        c2.takeIf { it.isNotBlank() }?.let {
            h(true)
        }
    }
}
@Composable
fun PantallaPrincipal(modificador: Modifier)
{
    //Declaro e instancio el objeto viewmodel
    val miviewmodel: UsuarioViewModel=viewModel()
    var login by remember{mutableStateOf("")}
      var pass by remember { mutableStateOf("") }
    var tipo_usuario=remember { TipoUsuario.NORMAL }
    var pass_visible by remember { mutableStateOf(false) }
    var boton_habilitado by remember { mutableStateOf(false) }
    Column(modifier = modificador.fillMaxSize().padding(top = 32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        //Login
       TextField(
           value = login,
           label={Text("Login")},
           onValueChange = {texto_escrito->
               login = texto_escrito
               Log.i("mensaje","Dentro de onvalueChange :$texto_escrito")



               habilitar_boton(login,pass){it->
                   boton_habilitado=it
               }


//El mismo efecto en versión clasica
               /*        if((login!="")&&(pass!=""))
               {
                   boton_habilitado=true
               }
               else
               {
                   boton_habilitado=false
               }
           */
           }
           )
        Spacer(modifier = Modifier.padding(top=32.dp))
        //Password
        TextField(
            value = pass,
            label = {Text("Password")},
            visualTransformation = if(pass_visible){
                VisualTransformation.None
            }
            else
            {
                PasswordVisualTransformation()
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            trailingIcon = {
                val icon=if(pass_visible){
                    Icons.Default.VisibilityOff}
                else{
                    Icons.Default.Visibility
                }
                IconButton(onClick = {pass_visible=!pass_visible}) {
                    Icon(imageVector = icon, contentDescription = "hola")
                }
            },
            onValueChange = {
                pass=it



                //state hosting
               habilitar_boton(login,pass){it->
                    boton_habilitado=it
                }
            }
        )

        Spacer(modifier = Modifier.padding(top=32.dp))
        MiExposedDropDownMenuBox(){
            tipo_usuario=it
        }
        Spacer(modifier = Modifier.padding(top=64.dp))
        Button(onClick = {
            //Añado usuario a la lista
           miviewmodel.añadir_usuario(Usuario(login,pass,tipo_usuario))

        }, enabled = boton_habilitado) {
            Text(text="AÑADIR USUARIO")
        }
        Spacer(Modifier.padding(top=8.dp))

        //LazyColumn
        LazyColumn(Modifier.fillMaxWidth())
        {
            items(miviewmodel.usuarios){
                usuario->

                //Funcion composable
                Elemento_Lista(usuario)


            }

        }



    }
}
@Composable
fun Elemento_Lista(usuario: Usuario)
{
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
        elevation = CardDefaults.cardElevation(4.dp)

    ){
        Row(Modifier.padding(12.dp).fillMaxWidth().background(Color.Yellow), verticalAlignment = Alignment.CenterVertically){

            Image(painterResource(R.drawable.usuario), contentDescription = "")
            Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(usuario.login, style = MaterialTheme.typography.bodyLarge)
                Spacer(Modifier.padding(top=4.dp))
                Text(usuario.tipo_usuario.name)

            }


        }
    }
}

@Preview
@Composable
fun ItemPreview()
{
    Elemento_Lista(Usuario("pepe","pepe", TipoUsuario.NORMAL))
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MiExposedDropDownMenuBox(modificador: Modifier= Modifier,f:(TipoUsuario)->Unit)
{
    var texto by remember { mutableStateOf("") }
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
                /* Lo mismo que antes pero de forma casera */
                /*
                 if(menu_expandido==true)
                {
                    Image(painterResource(R.drawable.outline_keyboard_control_key_24), contentDescription = "")
                }
                else
                {
                    Image(painterResource(R.drawable.outline_keyboard_arrow_down_24), contentDescription = "")
                }
                 */
            }
        )

        DropdownMenu(
            expanded = menu_expandido,
            onDismissRequest = {
              menu_expandido=false
            }, //Cuando se cierra el menu lo que quiero hacer
        )
        {
            //Muestro las opciones de menu
            TipoUsuario.values().forEach {elemento_enum->
                DropdownMenuItem(
                    text= {


                            Text(elemento_enum.name) },
                    onClick = {
                        valor_seleccionado=elemento_enum
                        menu_expandido=false
                        f(valor_seleccionado)
                    }
                    )
            }


        }
    }
}

@Preview
@Composable
fun Pantalla_preview()
{
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        PantallaPrincipal(Modifier.padding(innerPadding))

    }
}



