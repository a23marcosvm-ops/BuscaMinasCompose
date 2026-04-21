package org.example.project.vistaModelo

import androidx.compose.runtime.*
import kotlinx.coroutines.*
import org.example.project.modelo.Buscaminas
import org.example.project.modelo.EstadoPartida // Importación limpia

class EstadoJuego(val filas: Int, val columnas: Int, val dificultad: Int) {
    private val juego = Buscaminas(filas, dificultad)

    var textoReloj by mutableStateOf("00:00:00")
    var mensajeEstado by mutableStateOf("¡SUERTE!")
    var terminado by mutableStateOf(false)
    var refresco by mutableStateOf(0)

    init {
        CoroutineScope(Dispatchers.Default).launch {
            while (true) {
                val ahora = java.time.LocalTime.now()
                textoReloj = ahora.format(java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss"))
                delay(1000)
            }
        }
    }

    fun destapar(f: Int, c: Int) {
        if (!terminado) {
            juego.destapar(f, c)
            actualizarUI()
        }
    }

    fun ponerBandera(f: Int, c: Int) {
        if (!terminado) {
            juego.flag(f, c)
            refresco++
        }
    }

    private fun actualizarUI() {
        refresco++
        when (juego.estado) {
            EstadoPartida.GANADO -> { mensajeEstado = "¡VICTORIA!"; terminado = true }
            EstadoPartida.PERDIDO -> { mensajeEstado = "DERROTA."; terminado = true }
            else -> { mensajeEstado = "Jugando..." }
        }
    }

    fun obtenerSimbolo(f: Int, c: Int): String = juego.obtenerSimbolo(f, c)
}