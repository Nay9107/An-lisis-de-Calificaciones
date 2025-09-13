package com.example.hola_4a

class AnalizadorCalificaciones {

    private val calificaciones = mutableListOf<Float>()

    fun agregarCalificacion(calificacion: Float) {
        require(value = calificacion in 0.0f..10.0f) {
            "La calificación debe estar entre 0 y 10"
        }
        calificaciones.add(calificacion)
    }

    fun calcularPromedio(): Float {
        require(value = calificaciones.isNotEmpty()) {
            "No hay calificaciones para calcular"
        }
        return String.format("%.2f", calificaciones.average()).toFloat()
    }

    fun contarAprobadas(): Int =
        calificaciones.count { it >= 7.0f }

    fun contarReprobadas(): Int =
        calificaciones.count { it < 7.0f }
}