package com.example.mi_proyecto_4b

class Datos {
    /*
       * Tipos de datos en Kotlin:
       * Enteros: Byte, Short, Int, Long
       * Decimales: Float, Double
       * Booleanos: Boolean
       * Caracteres: Char
       * Cadenas: String
    */

    fun ejemplo1() {
        // Variables: val (inmutable, como constante), var (mutable)
        var score: Int = 0
        val calificacion: Byte = 100
        val name: String = "Garnol..."

        println("Hola: $name")
        println("Score inicial: $score")

        // Incrementamos el score
        score += 50
        println("Nuevo Score: $score")
        println("Calificación: $calificacion")
    }

    fun entradasSalidas() {
        println("Capturar un valor entero...")
        val numero = readln().toInt()
        println("El valor capturado es: $numero")
    }

    fun suma(num1: Int, num2: Int): Int {
        return num1 + num2
    }
}