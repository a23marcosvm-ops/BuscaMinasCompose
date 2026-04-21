package org.example.project.modelo

class Celda {
        var esMina = false
        var tieneBandera = false
        var minasAlrededor = 0

        //usando 2 variables, se hace mas legible mas tarde en el codigo
        var estaTapada = true
        var estaDestapada = false
            get() = !estaTapada
            set(valor) {
                field = valor
                estaTapada = !valor
            }

}