package com.example.practica2

class AnalizadorCalificaciones {

    var calificaciones = mutableListOf<Float>()

    fun Captura(){
        for (i in 1..7) {
            println("Ingresa la calificacion $i")
            var x = readln().toFloat()
            calificaciones.add(x)
        }
    }
    fun imprime()
    {
        println("Las calificaciones capturadas son...")
        for (i in 1..calificaciones.size){
            println("La calificacion numero ${i} es ${calificaciones [i-1]}")
        }
    }
    fun CalcularPromedio(): Float
    {
        var prom = calificaciones.sum()/7
        return prom
    }

    fun contarAprobadas(): Int{
        //Devuelve el numero de materias con calificacion igual o mayor a 7
        return calificaciones.count{it >= 7}
    }
    fun contarReprobadas(): Int {
        //Devuelve el numero de materias con calificacion igual o menor a 7
        return calificaciones.count{it <7}
    }
    fun obtenerCalificacionMaxima():Float {
        var maximo=calificaciones.maxOrNull()
        return maximo?: 0f //Si esta vacio devuelve 0
    }
    fun obtenerCalificacionMinima():Float
    {
        var minimo=calificaciones.min()
        return minimo
    }
}