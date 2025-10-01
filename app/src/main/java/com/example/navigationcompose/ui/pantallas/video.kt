package com.example.navigationcompose.ui.pantallas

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
import androidx.navigation.NavHostController
import com.example.navigationcompose.ui.controladores.navegacion.Canal
import com.example.navigationcompose.ui.controladores.navegacion.Configuracion

@Composable
fun PantallaVideo(modificador: Modifier = Modifier, controlador_de_navegacion: NavHostController){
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
            .clickable { controlador_de_navegacion.navigate(Configuracion)})
        Text("Ir a canal", modifier = Modifier
            .padding(15.dp)
            .clickable { controlador_de_navegacion.navigate(Canal)})
    }
}