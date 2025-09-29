package com.example.navigationcompose.ui.controladores.navegacion

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun NavegacionInicio(modificador: Modifier = Modifier){
    val controlador_de_navegacion = rememberNavController()

    NavHost(navController = controlador_de_navegacion, startDestination = "Inicio"){
        composable("Inicio"){
            Column(modifier = modificador
                .fillMaxSize()
                .background(Color.Red)){

                Text("En pantalla de inicio"
                )
                Text("Ir a video", modifier = Modifier
                    .padding(15.dp)
                    .clickable { controlador_de_navegacion.navigate("Video")})

                Text("Ir a configuracion", modifier = Modifier
                    .padding(15.dp)
                    .clickable { controlador_de_navegacion.navigate("Configuracion")})
                Text("Ir a canal", modifier = Modifier
                    .padding(15.dp)
                    .clickable { controlador_de_navegacion.navigate("Canal")})
            }
        }

        composable("Videos"){
            Column(modifier = modificador
                .fillMaxSize()
                .background(Color.Yellow)){

                Text("En pantalla de videos"
                )
                Text("Ir a inicio", modifier = Modifier
                    .padding(15.dp)
                    .clickable { controlador_de_navegacion.popBackStack()})

                Text("Ir a configuracion", modifier = Modifier
                    .padding(15.dp)
                    .clickable { controlador_de_navegacion.navigate("Configuracion")})
                Text("Ir a canal", modifier = Modifier
                    .padding(15.dp)
                    .clickable { controlador_de_navegacion.navigate("Canal")})
            }

        }

        composable("Configuracion"){
            Column(modifier = modificador
                .fillMaxSize()
                .background(Color.Cyan)){

                Text("En pantalla de configuracion"
                )
                Text("Ir a inicio", modifier = Modifier
                    .padding(15.dp)
                    .clickable { controlador_de_navegacion.popBackStack()})
                Text("Ir a video", modifier = Modifier
                    .padding(15.dp)
                    .clickable { controlador_de_navegacion.navigate("Video")})
                Text("Ir a canal", modifier = Modifier
                    .padding(15.dp)
                    .clickable { controlador_de_navegacion.navigate("Canal")})
            }
        }

        composable("Canal"){
            Column(modifier = modificador
                .fillMaxSize()
                .background(Color.Green)){

                Text("En pantalla de canal"
                )
                Text("Ir a inicio", modifier = Modifier
                    .padding(15.dp)
                    .clickable { controlador_de_navegacion.popBackStack()})
                Text("Ir a video", modifier = Modifier
                    .padding(15.dp)
                    .clickable { controlador_de_navegacion.navigate("Video")})

                Text("Ir a configuracion", modifier = Modifier
                    .padding(15.dp)
                    .clickable { controlador_de_navegacion.navigate("Configuracion")})

            }
        }
    }
}