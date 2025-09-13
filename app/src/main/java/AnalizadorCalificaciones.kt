package com.example.mi_proyecto_4b

class AnalizadorCalificaciones {
    var Calificaciones = mutableListOf<Float>()

    fun capturar() {
        println("Capturar calificaciones:")
        for (i in 1..7) {
            print("Calificacion $i: ")
            val x = readln().toFloat()
            Calificaciones.add(x)
        }
    }

    fun calcularPromedio(): Float {
        return Calificaciones.average().toFloat()
    }

    fun contarAprobadas(): Int {
        var aprobadas = 0
        for (cal in Calificaciones) {
            if (cal >= 7) {
                aprobadas++
            }
        }
        return aprobadas
    }

    fun contarReprobadas(): Int {
        var reprobadas = 0
        for (cal in Calificaciones) {
            if (cal < 7) {
                reprobadas++
            }
        }
        return reprobadas
    }

    fun obtenerCalificacionMaxima(): Float? {
        return Calificaciones.maxOrNull()
    }

    fun obtenerCalificacionMinima(): Float? {
        return Calificaciones.minOrNull()
    }
}
