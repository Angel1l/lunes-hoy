package com.example.myapplication

import android.graphics.Bitmap
import android.icu.util.Calendar
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme
import java.time.LocalDateTime
import androidx.compose.ui.res.painterResource
import androidx.core.graphics.createBitmap


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Lista de reservas",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

data class Reserva(
    val cod_reserva: String,
    val telefono: String,
    val fecha1: String,
    val hora: String,
    val fecha: LocalDateTime?
)
val reservas= mutableStateListOf<Reserva>()

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column(modifier= Modifier.fillMaxSize().padding(10.dp,0.dp), verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text("$name",color = Color.Blue,
            fontWeight = FontWeight.Bold,
            style = TextStyle(fontSize = 24.sp))
        var cod_reserva by remember { mutableStateOf("") }
        var telefono by remember { mutableStateOf("") }
        var fecha by remember { mutableStateOf("") }
        var hora by remember { mutableStateOf("") }

        OutlinedTextField(
            value = cod_reserva,
            onValueChange = {cod_reserva = it},
            label = {Text("Código de reserva")},
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = telefono,
            onValueChange = {telefono = it},
            label = {Text("Telefono")},
            modifier = Modifier.fillMaxWidth()
        )
        Row(modifier= Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = fecha,
                onValueChange = {fecha = it},
                label = {Text("Fecha")},
                modifier = Modifier.fillMaxWidth(0.5f)
            )
            Spacer(modifier= Modifier.fillMaxWidth(0.2f))
            OutlinedTextField(
                value = hora,
                onValueChange = {hora = it},
                label = {Text("Hora")},
                modifier = Modifier.fillMaxWidth(0.6f)
            )
        }
        Button(
            onClick = {
                val calendario = Calendar.getInstance()
                val ingreso_fecha = LocalDateTime.of(
                    calendario.get(Calendar.YEAR),
                    calendario.get(Calendar.MONTH),
                    calendario.get(Calendar.DAY_OF_MONTH),
                    calendario.get(Calendar.HOUR_OF_DAY),
                    calendario.get(Calendar.MINUTE),
                    calendario.get(Calendar.SECOND)
                )

                val nueva_reserva = Reserva(cod_reserva, telefono,  fecha, hora,ingreso_fecha)
                reservas.add(nueva_reserva)
                cod_reserva = ""
                telefono = ""
                fecha = ""
                hora = ""
            },

            ) { Text("Agregar reserva")}
        LazyColumn {
            itemsIndexed(reservas){
                    indice, reserva -> ImprimirReserva(indice,reserva)
            }
        }

    }
}
@Composable
fun ImprimirReserva(indice:Int,reserva: Reserva){
    Text("Codigo de reserva: " + reserva.cod_reserva)
    Text("Telefono: " + reserva.telefono)
    Text("Fecha: " + reserva.fecha)
    Text("Hora: " + reserva.hora)
    Image(
        painter = painterResource(
            id= android.R.drawable.ic_delete),
        modifier = Modifier.clickable{
            reservas.removeAt(indice)
        },
        alignment = Alignment.Center,
        contentDescription = "eliminar"
    )

    Divider(modifier = Modifier.fillMaxWidth().width(4.dp), color = Color.Magenta)
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("Android")
    }
}