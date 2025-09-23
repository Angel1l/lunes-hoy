package com.example.miaplicacion_datos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.miaplicacion_datos.ui.theme.MIAPLICACION_DATOSTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MIAPLICACION_DATOSTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Proyecto de maniplacion de datos",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(20.dp)) {
        Text(
            "$name", textAlign =
                TextAlign.Center,
            color = Color.Green,
            fontWeight = FontWeight.Bold
        )
    }
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center)
    {
        var datos by remember { mutableStateOf("") }
        var salida by remember { mutableStateOf("") }
        val vector = IntArray(size = 10)

        OutlinedTextField(
            value = datos,
            onValueChange = {datos = it},
            label =  {
                Text("Introdusca numeros para ordenarlo")
            },
            modifier= Modifier
                .fillMaxWidth()
                .padding(10.dp),
            singleLine = true
        )
        Text(
            datos
        )
        Button(onClick = {

        })
        {}
        Button(
            onClick = {
                var i: Int = 0
                var longitud: Int = 0
                var contador: Int = 0
                for (x in datos){
                    if(x!= ','){
                        vector [i]= x.toString().toInt()
                        i++
                    }
                }
                vector.sort()
                longitud = vector.size
                for ( y in vector){
                    salida = salida + y.toString()
                    contador ++
                    if (contador<longitud){
                        salida = salida +","
                    }
                }
            },
            modifier= Modifier.padding(10.dp)

        )

        {Text("ordenar" + vector) }
        Text(
            text = "vector ordenanado de mayor a menor : "+ salida,
            color = Color.Red,
            modifier= Modifier.padding(10.dp)
        )
        Text(text = ""
        )
        var numeros by remember {mutableStateOf("")}
        var res by remember {mutableStateOf("")}
        fun ordenarNumerso (input:String): String{
            val numbers = input.split(",")
                .mapNotNull { it.trim().toIntOrNull() }
                .sorted()
            return numbers.joinToString(",")
        }

        OutlinedTextField(
            value = numeros,
            onValueChange = { numeros =it},
            label= {Text("Numeros ordenados")}
        )

        Button(onClick = {
            res =ordenarNumerso(numeros)
        }) {Text("ordenar") }
        Text(
            "Vector ordenado de menor a mayor: \n" + res,
            color = Color.Red)
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MIAPLICACION_DATOSTheme {
        Greeting("Android")
    }
}