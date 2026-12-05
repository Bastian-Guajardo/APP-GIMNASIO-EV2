package com.example.migym

object MisEjercicios {

    val lista = mutableListOf<Ejercicio>(
        Ejercicio("Press de Banca", "Pecho", 4, "90 seg"),
        Ejercicio("Sentadillas con Barra", "Piernas", 4, "120 seg"),
        Ejercicio("Dominadas", "Espalda", 3, "60 seg"),
        Ejercicio("Press Militar", "Hombros", 3, "60 seg"),
        Ejercicio("Curl de Bíceps", "Brazos", 3, "45 seg"),
        Ejercicio("Crunch Abdominal", "Abdomen", 4, "30 seg")
    )

    fun agregar(nombre: String, grupo: String): Boolean {
        if (lista.any { it.nombre.equals(nombre, ignoreCase = true) }) {
            return false
        }
        lista.add(Ejercicio(nombre, grupo, 3, "60 seg"))
        return true
    }

    fun quitar(nombre: String) {
        lista.removeAll { it.nombre.equals(nombre, ignoreCase = true) }
    }
}
