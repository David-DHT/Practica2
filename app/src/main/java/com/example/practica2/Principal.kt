package com.example.practica2

fun main(){
//David Hernandez Torres
    var calificacion = AnalizadorCalificaciones()

    calificacion.Captura()
    //calificacion.imprime

    println("El promedio de las calificaciones es ${calificacion.CalcularPromedio()}")
    println("El numero de materias aprobadas con calificacion mayor a 6 fueron ${calificacion.contarAprobadas()}")
    println("El numero de materias reprobadas con calificacion menor a 6 fueron ${calificacion.contarReprobadas()}")
    println("La calificacion maximo fue de ${ calificacion.obtenerCalificacionMaxima() }")
    println("La calificacion minima fue de ${ calificacion.obtenerCalificacionMinima() }")
}