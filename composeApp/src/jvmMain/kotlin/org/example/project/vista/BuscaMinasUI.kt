package org.example.project.vista

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.example.project.vistaModelo.EstadoJuego

import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.isSecondaryPressed
import androidx.compose.ui.input.pointer.isPrimaryPressed
import androidx.compose.foundation.gestures.forEachGesture
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.consumeAllChanges

@Composable
fun BuscaminasUI(estado: EstadoJuego) {
    var modoBandera by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Cabecera
        Text("🕒 ${estado.textoReloj}", style = MaterialTheme.typography.h4)
        Spacer(modifier = Modifier.height(8.dp))
        Text(estado.mensajeEstado, style = MaterialTheme.typography.h6)

        Spacer(modifier = Modifier.height(8.dp))

        // Contenedor del tablero
        Box(
            modifier = Modifier
                .weight(1f) // Usa el espacio restante
                .fillMaxWidth(),
            contentAlignment = Alignment.Center // Centra el tablero si sobran bordes
        ) {
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .aspectRatio(1f) // <--- ESTO garantiza que el tablero sea un cuadrado total
                    .background(Color.Gray)
                    .padding(4.dp)
            ) {
                for (f in 0 until estado.filas) {
                    Row(modifier = Modifier.weight(1f)) {
                        for (c in 0 until estado.columnas) {
                            val simbolo = if (estado.refresco >= 0) estado.obtenerSimbolo(f, c) else ""

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .aspectRatio(1f)
                                    .padding(1.dp)
                                    .background(if (simbolo == "■" || simbolo == "🚩") Color.LightGray else Color.White)
                                    .pointerInput(Unit) {
                                        // Escuchamos eventos de ratón de forma perpetua
                                        awaitPointerEventScope {
                                            while (true) {
                                                val event = awaitPointerEvent()
                                                // Verificamos si es un evento de presionar el botón
                                                if (event.type == PointerEventType.Press) {
                                                    val change = event.changes.first()

                                                    if (event.buttons.isSecondaryPressed) {
                                                        // CLICK DERECHO
                                                        estado.ponerBandera(f, c)
                                                        change.consume()
                                                    } else if (event.buttons.isPrimaryPressed) {
                                                        // CLICK IZQUIERDO
                                                        estado.destapar(f, c)
                                                        change.consume()
                                                    }
                                                }
                                            }
                                        }
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = if (simbolo == "■") "" else simbolo,
                                    color = if (simbolo == "💣") Color.Red else Color.Black,
                                    style = MaterialTheme.typography.body2
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}