package com.example.mi_proyecto_4b
fun main()
{
   val analisis = AnalizadorCalificaciones()

   // Captura de calificaciones
   for (i in 1..7) {
      println("Captura la calificación $i:")
      val cal = readln().toFloat()
      analisis.Calificaciones.add(cal) // o analisis.agregarCalificacion(cal)
   }

   // Resultados
   println("Promedio final: ${analisis.calcularPromedio()}")
   println("Materias aprobadas: ${analisis.contarAprobadas()}")
   println("Materias reprobadas: ${analisis.contarReprobadas()}")
   println("Calificacion mas alta: ${analisis.obtenerCalificacionMaxima()}")
   println("Calificacion mas baja: ${analisis.obtenerCalificacionMinima()}")
}