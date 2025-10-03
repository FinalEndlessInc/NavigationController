package com.example.navigationcompose.ui.controladores.navegacion

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.navigationcompose.ui.atomos.OpcionNavegacion

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaPrincipal(){
    val controlador_de_navegacion = rememberNavController()
    var pantalla_seleccionada by remember { mutableStateOf(0) }
    Scaffold(
        topBar ={
            TopAppBar(title = {
                Text("Wenas gente")
            },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Blue,
                    titleContentColor = Color.White
                ))
        },
        bottomBar = {
            BottomAppBar(containerColor = Color.Cyan){
                Row(modifier = Modifier.fillMaxSize(), horizontalArrangement = Arrangement.SpaceAround){
                    Text("Ir a video", color = Color.DarkGray, modifier = Modifier.clickable {
                        pantalla_seleccionada = 0
                        controlador_de_navegacion.navigate(Video)
                    })
                    OpcionNavegacion(texto = "Ir a inicio",
                        seleccionado = pantalla_seleccionada == 1,
                        al_pulsar = {
                            pantalla_seleccionada = 0
                            controlador_de_navegacion.navigate(Inicio)
                    })
                    Text("Ir a inicio", color = Color.DarkGray, modifier = Modifier.clickable {
                        pantalla_seleccionada = 1
                        controlador_de_navegacion.navigate(Inicio)
                    })
                    Text("Ir a canal",
                        color = if(pantalla_seleccionada == 2) Color.Red else Color.Green,
                        modifier = Modifier.clickable {
                            pantalla_seleccionada = 2
                            controlador_de_navegacion.navigate(Canal)
                    })
                }
            }
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        NavegacionInicio(modificador = Modifier.padding(innerPadding),controlador_de_navegacion)
    }
}

@Preview(showBackground = true)
@Composable
fun PrevistaPantallaPrincipal(){
    PantallaPrincipal()
}