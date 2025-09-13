package com.example.hola_4a

fun main() {
    println("*****ANALIZADOR DE CALIFICACIONES*****")
    pitnln ("=".repeat(n=40))

    val analaizador = AnalizadorDeCalificaciones()

    println ("\n ingrea las 7 calificaciones")
    for (i in 1..7) {
        var calificacionValida = false
        while (!calificacionValida) {
            try {
                print("Calificación $i: ")
                val input = readln()

                if (input.isBlank()) {
                    println(" Error")
                    continue
                }
                val calificacion = input.toFloat()

                if (calificacion < 0f || calificacion > 10f) {
                    println("Error")
                    continue
                }
                analizador.agregarCalificacion(calificacion)
                calificacionValida = true
            } catch (e: Exception) {
                println("Error: entrada inválida")
            }
        }

    }
    println("\n" + "=".repeat(n = 40))
    println(" RESULTADOS")
    println("=".repeat(n = 40))

    println("\n Calificaciones ingresadas")
    analizador.obtenerTodas().forEachIndexed { index, calif ->
        println("  Materia ${index + 1}: $calif")
    }

    println("\n Estadísticas")
    println(" Promedio final: %.2f".format(analizador.calcularPromedio()))
    println(" Materias aprobadas: ${analizador.contarAprobadas()}")
    println(" Materias reprobadas: ${analizador.contarReprobadas()}")
    println(" Calificación más alta: ${analizador.obtenerMaxima() ?: "N/A"}")
    println(" Calificación más baja: ${analizador.obtenerMinima() ?: "N/A"}")

    val promedio = analizador.calcularPromedio()
    println("\n Análisis final:")
    when {
        promedio > 9.0f -> println(" Excelente desempeño! ")
        promedio >= 8.0f -> println(" Buen trabajo,puedes mejorar ")
        promedio >= 7.0f -> println(" puedes esforzarte mas...")
        else -> println(" Necesitas esforzarte más ")
    }

}