package org.example.project.vista

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.project.vistaModelo.EstadoJuego

// Definimos los pasos de la configuración
enum class Pantalla {
    MENU_TAMANO, MENU_DIFICULTAD, EN_JUEGO
}

@Composable
fun BuscaMinasApp() {
    var pantallaActual by remember { mutableStateOf(Pantalla.MENU_TAMANO) }
    var ladoElegido by remember { mutableStateOf(10) }
    var dificultadElegida by remember { mutableStateOf(1) }

    var estadoJuego by remember { mutableStateOf<EstadoJuego?>(null) }

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.padding(16.dp)
            ) {
                when (pantallaActual) {
                    Pantalla.MENU_TAMANO -> {
                        Text("Selecciona el tamaño del tablero:", style = MaterialTheme.typography.h5)
                        Spacer(Modifier.height(20.dp))
                        listOf(5, 10, 15, 20).forEach { tam ->
                            Button(
                                onClick = {
                                    ladoElegido = tam
                                    pantallaActual = Pantalla.MENU_DIFICULTAD
                                },
                                modifier = Modifier.width(200.dp).padding(4.dp)
                            ) {
                                Text("$tam x $tam")
                            }
                        }
                    }

                    Pantalla.MENU_DIFICULTAD -> {
                        Text("Selecciona la dificultad:", style = MaterialTheme.typography.h5)
                        Spacer(Modifier.height(20.dp))
                        val dificultades = listOf("1 - Fácil", "2 - Medio", "3 - Difícil")
                        dificultades.forEachIndexed { index, nombre ->
                            Button(
                                onClick = {
                                    dificultadElegida = index + 1
                                    // empezamos partida
                                    estadoJuego = EstadoJuego(ladoElegido, ladoElegido, dificultadElegida)
                                    pantallaActual = Pantalla.EN_JUEGO
                                },
                                modifier = Modifier.width(200.dp).padding(4.dp)
                            ) {
                                Text(nombre)
                            }
                        }
                    }

                    Pantalla.EN_JUEGO -> {
                        estadoJuego?.let { juego ->
                            //  opcion de reiniciar partida
                            if (juego.terminado) {
                                Button(
                                    onClick = { pantallaActual = Pantalla.MENU_TAMANO },
                                    colors = ButtonDefaults.buttonColors(backgroundColor = MaterialTheme.colors.secondary),
                                    modifier = Modifier.padding(bottom = 10.dp)
                                ) {
                                    Text("NUEVA PARTIDA")
                                }
                            }

                            BuscaminasUI(juego)
                        }
                    }
                }
            }
        }
    }
}