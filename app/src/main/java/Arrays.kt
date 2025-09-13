package com.example.mi_proyecto_4b

    class Arrays {

        fun ejemplo() {
            val calificaciones = mutableListOf(10, 5, 9, 7, 8, 7, 8)

            println("Primer calificacion: ${calificaciones[0]}")

            var i = 1
            for (c in calificaciones) {
                println("La calificacion $i es: $c")
                i++
            }

            calificaciones.add(6)
            println("Después de agregar un elemento: $calificaciones")
        }
    }