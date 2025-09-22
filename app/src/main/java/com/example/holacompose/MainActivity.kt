package com.example.holacompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.holacompose.ui.theme.HolaComposeTheme
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row

import androidx.compose.runtime.*              // remember, mutableStateOf, by
import androidx.compose.foundation.layout.*    // Column, Row, Spacer, fillMaxSize, etc.
import androidx.compose.ui.unit.dp             // Para usar dp
import androidx.compose.animation.core.animateDpAsState // Animaciones con dp
import androidx.compose.foundation.background
import androidx.compose.ui.unit.sp             // Para manejar tamaños de texto
import androidx.compose.ui.platform.LocalDensity // Para convertir dp a sp
import androidx.compose.ui.Alignment           // Para Alignment.CenterHorizontally
import androidx.compose.ui.graphics.Color


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            //MyComponent()
            CounterComponent()
            //EasyAnimationExample()
        }
    }
}

@Composable
fun MyComponent() {
    Row () {
        MyImage()
        MyTexts()
    }
}
@Composable
fun MyImage(){
    Image(
        painterResource(R.drawable.ic_launcher_background),
        "Mi imagen de prueba"
    )
}
@Composable
fun MyTexts(){
    Column {
        Text("Hola esto es Jetpack Compose 🎉")
        Text("¿Preparado?")
    }
}
@Composable
fun MyText (text: String) {
    Text(text)
}
@Composable
fun CounterComponent() {
    // Estado del contador
    var count by remember { mutableStateOf(0) }
    // Animación que cambia el tamaño del texto según el valor
    val animatedSize by animateDpAsState(
        targetValue = if (count % 2 == 0) 28.dp else 40.dp,
        label = "textSizeAnim"
    )
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Has hecho clic $count veces",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(8.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { count++ }) {
            Text("Haz clic aquí")
        }
        Spacer(modifier = Modifier.height(16.dp))
        // Texto que cambia de tamaño con animación
        Text(
            text = "Animación 🎨",
            fontSize = with(LocalDensity.current)
            { animatedSize.toSp() }
        )
    }
}

@Composable
fun EasyAnimationExample() {
    var isRed by remember { mutableStateOf(true) }

    // Animación de color
    val backgroundColor by animateColorAsState(
        targetValue = if (isRed) Color.Red else Color.Blue,
        label = "colorAnim")
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor) // Fondo animado
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally)
    { Text(
            "Pulsa el botón para cambiar el color 🎨",
            color = Color.White)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { isRed = !isRed }) {
            Text("Cambiar color")
        }
    }
}

@Preview
@Composable
fun PreviewTexts() {
    //MyComponent()
    //CounterComponent()
    EasyAnimationExample()
}
