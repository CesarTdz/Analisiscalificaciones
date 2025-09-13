package com.example.mi_proyecto_4b

class MutableArrays {
    private val calificaciones = mutableListOf<Float>()
    private val productos = mutableListOf<Producto>()

    fun capturar() {
        println("Ejemplo de una data class")
        productos.add(Producto("Galletas", 20.00F))

        println("Captura las calificaciones...")
        for (i in 1..7) {
            print("Captura la calificacion $i: ")
            val x = readln().toFloat()
            calificaciones.add(x)
        }
    }

    fun imprimir() {
        println("\nLas calificaciones capturadas son...")
        for ((i, cal) in calificaciones.withIndex()) {
            println("La calificación num ${i + 1} es $cal")
        }

        println("\nLos productos registrados son...")
        for (p in productos) {
            println("Producto: ${p.nombre}, Precio: ${p.precio}")
        }
    }
}