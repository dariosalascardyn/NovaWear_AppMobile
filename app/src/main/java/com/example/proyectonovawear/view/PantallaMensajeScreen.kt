package com.example.proyectonovawear.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.proyectonovawear.controller.ChatViewModel

import com.example.proyectonovawear.model.Mensaje


// Composable de ejemplo para la pantalla de mensajes
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun pantallaMensaje(    navController: NavController,
                        appNavController: NavController,
                        productoId: Long,
                        productoNombre: String,
                        chatViewModel: ChatViewModel = viewModel()
) {
    var nuevoMensaje by remember { mutableStateOf("") }
    // Obtener el chat asociado al producto desde el ViewModel
    val chat = chatViewModel.getChatForProduct(productoId, productoNombre)


    Scaffold(
        topBar = {
            TopAppBar(
                colors = topAppBarColors(
                    containerColor = Color(0xFF9E9E9E),
                    titleContentColor = Color.Black
                ),
                title = {
                    Text("Mensajes")
                },
                actions = {
                    Button(
                        onClick = {
                            appNavController.navigate("login")
                            // para que el usuairo no pueda volver atras al cerrar sesion y borrar
                            // el contenido anterior
                            {popUpTo(0)}
                        }
                    ) {
                        Text("CERRAR SESION")
                    }
                }
            )

        }

    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(vertical = 12.dp),
                reverseLayout = true // muestra mensajes de abajao hacia arriba

            ) {
                items(
                    chat.mensajes.reversed(),
                    key = { it.id }
                ) {  mensaje ->
                    tarjetaMensaje(mensaje = mensaje)
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically

            ) {
                OutlinedTextField(
                    value = nuevoMensaje,
                    onValueChange = {nuevoMensaje = it},
                    label = { Text("Escribe un mensaje")},
                    modifier = Modifier.weight(1f)
                )

                Spacer(Modifier.width(8.dp))

                Button(
                    onClick = {
                        if(nuevoMensaje.isNotBlank()){
                            // aqui se crea nuevo mensaaajee
                            val nuevoMensaje2 = Mensaje(
                                id = System.currentTimeMillis(),
                                contenido = nuevoMensaje,
                                fecha = "ahora", // esto es una simulacion?????
                                esMio = true

                            )
                            // aqui agregamos el mensaje a la lista
                            chatViewModel.addMessage(productoId, productoNombre, nuevoMensaje2)
                            // se inicia vacio o se limpia el mesnaje
                            nuevoMensaje = " "
                        }

                    },
                    // para desabilitar el boton
                    enabled = nuevoMensaje.isNotBlank()
                ) {
                    Text("ENVIAR")
                }


            }



        }
    }
}