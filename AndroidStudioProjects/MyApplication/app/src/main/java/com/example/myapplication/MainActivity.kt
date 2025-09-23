package com.example.myapplication

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "mi primer proyecto",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column(modifier = Modifier.padding(10.dp)) {
        Text("$name")
        var divisor: Int = 2
        var dividendo = 13
        if (dividendo % divisor == 0) {
            Text("El dividendo $dividendo es par")
        } else {
            Text("El dividendo $dividendo es impar")
        }
    }
    Column(modifier = Modifier.padding(10.dp)) {
        var numero: Int = 8
        when (numero) {
            1 -> Text("El número es 1")
            2 -> Text("El número es 1")
            3 -> Text("El número es 1")
            4 -> Text("El número es 1")
            5 -> Text("El número es 1")
            else -> {
                Text("Ningun numero se cumplio")
            }
        }
    }
    LazyColumn (modifier = Modifier.padding(120.dp)){
        item {
            Text("Trabajando un lazycolumn")
        }
        item {
            Text("While")
            var num = 1
            while (num <= 20) {
                Text("numero: $num")
                num += 1
            }
        }
        item {
            Text("Do While")
            var num2 = 1
            do {
                Text("numero: $num2")
                num2 += 1
            } while (num2 >= 20)
        }
        item {
            Text("FOR")
            for (i in 1..5) {
                Text("Numero $i")
            }
        }
    }

    @Composable
    fun suma(x: Int, y: Int): Int {
        var resultado: Int
        resultado = x + y
        Text("$resultado")
        return resultado
    }

    @Composable
    fun multi(x: Int, y: Int): Int {
        var resultado: Int
        resultado = x * y
        Text("$resultado")
        return resultado

    }
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("Android")
    }
}
