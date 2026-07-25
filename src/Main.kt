fun main() {
    println("=== EJERCICIOS CLASE 1 ===\n")

    // Llamadas a todos los ejercicios
    ejercicio1()
    ejercicio2()
    ejercicio3()
    ejercicio4()
    ejercicio5()
    ejercicio6()
    ejercicio7()
    ejercicio8()
    ejercicio9()
    ejercicio10()
}

// EJERCICIO 1: Saludo Personalizado
fun saludar(nombre: String, edad: Int) {
    println("¡Hola, $nombre! Tienes $edad años y estás aprendiendo Kotlin.")
}

fun ejercicio1() {
    println("--- Ejercicio 1: Saludo Personalizado ---")
    print("Ingresa tu nombre: ")
    val nombre = readlnOrNull() ?: "Usuario"
    print("Ingresa tu edad: ")
    val edad = readlnOrNull()?.toIntOrNull() ?: 0

    saludar(nombre, edad)
    println()
}

// EJERCICIO 2: Calculadora Básica
fun ejercicio2() {
    println("--- Ejercicio 2: Calculadora Básica ---")
    print("Ingresa el primer número: ")
    val num1 = readlnOrNull()?.toDoubleOrNull() ?: 0.0
    print("Ingresa el segundo número: ")
    val num2 = readlnOrNull()?.toDoubleOrNull() ?: 0.0

    val suma = num1 + num2
    val resta = num1 - num2
    val multiplicacion = num1 * num2

    println("Suma: $suma")
    println("Resta: $resta")
    println("Multiplicación: $multiplicacion")

    if (num2 != 0.0) {
        val division = num1 / num2
        println("División: $division")
    } else {
        println("División: No se puede dividir entre cero.")
    }
    println()
}

// EJERCICIO 3: Clasificador de Edad
fun ejercicio3() {
    println("--- Ejercicio 3: Clasificador de Edad ---")
    print("Ingresa tu edad: ")
    val edad = readlnOrNull()?.toIntOrNull() ?: 0

    val categoria = when (edad) {
        in 0..12 -> "Niño"
        in 13..17 -> "Adolescente"
        in 18..64 -> "Adulto"
        in 65..120 -> "Adulto Mayor"
        else -> "Edad inválida"
    }

    println("Clasificación: $categoria\n")
}

// EJERCICIO 4: Contador Regresivo
fun ejercicio4() {
    println("--- Ejercicio 4: Contador Regresivo ---")
    print("Ingresa un número para iniciar la cuenta regresiva: ")
    var contador = readlnOrNull()?.toIntOrNull() ?: 5

    while (contador >= 0) {
        println("Cuenta: $contador")
        contador--
    }
    println("¡Tiempo agotado!\n")
}

// EJERCICIO 5: Promedio de 5 Notas
fun ejercicio5() {
    println("--- Ejercicio 5: Promedio de 5 Notas ---")
    var sumaNotas = 0.0

    for (i in 1..5) {
        print("Ingresa la nota $i: ")
        val nota = readlnOrNull()?.toDoubleOrNull() ?: 0.0
        sumaNotas += nota
    }

    val promedio = sumaNotas / 5
    println("El promedio final de las 5 notas es: $promedio\n")
}

// EJERCICIO 6: Validador de Datos (Null Safety)
fun ejercicio6() {
    println("--- Ejercicio 6: Validador de Datos (Null Safety) ---")
    print("Ingresa tu nombre (o deja en blanco): ")
    val entradaNombre: String? = readlnOrNull()?.takeIf { it.isNotBlank() }

    print("Ingresa tu edad (o deja en blanco): ")
    val entradaEdad: String? = readlnOrNull()?.takeIf { it.isNotBlank() }

    print("Ingresa tu altura en metros (o deja en blanco): ")
    val entradaAltura: String? = readlnOrNull()?.takeIf { it.isNotBlank() }

    val nombre: String = entradaNombre ?: "Desconocido"
    val edad: Int = entradaEdad?.toIntOrNull() ?: 0
    val altura: Double = entradaAltura?.toDoubleOrNull() ?: 0.0

    println("Datos validados -> Nombre: $nombre | Edad: $edad | Altura: ${altura}m\n")
}

// EJERCICIO 7: Función con Parámetros por Defecto
fun imprimirDatosPersonales(
    nombre: String = "Invitado",
    edad: Int = 18,
    ciudad: String = "Medellín"
) {
    println("Nombre: $nombre, Edad: $edad, Ciudad: $ciudad")
}

fun ejercicio7() {
    println("--- Ejercicio 7: Función con Parámetros por Defecto ---")
    println("Sin enviar parámetros:")
    imprimirDatosPersonales()

    println("Enviando parámetros personalizados:")
    imprimirDatosPersonales(nombre = "Luis", edad = 22, ciudad = "Bogotá")
    println()
}

// EJERCICIO 8: Tabla de Multiplicar
fun ejercicio8() {
    println("--- Ejercicio 8: Tabla de Multiplicar ---")
    print("Ingresa un número para ver su tabla de multiplicar: ")
    val numero = readlnOrNull()?.toIntOrNull() ?: 1

    println("Tabla del $numero:")
    for (i in 1..10) {
        println("$numero x $i = ${numero * i}")
    }
    println()
}

// EJERCICIO 9: Conversor de Temperatura
fun ejercicio9() {
    println("--- Ejercicio 9: Conversor de Temperatura ---")
    println("1. Convertir Celsius a Fahrenheit")
    println("2. Convertir Fahrenheit a Celsius")
    print("Selecciona una opción (1 o 2): ")
    val opcion = readlnOrNull()?.toIntOrNull() ?: 1

    print("Ingresa el valor de la temperatura: ")
    val temp = readlnOrNull()?.toDoubleOrNull() ?: 0.0

    when (opcion) {
        1 -> {
            val fahrenheit = (temp * 9 / 5) + 32
            println("$temp °C equivalen a $fahrenheit °F")
        }
        2 -> {
            val celsius = (temp - 32) * 5 / 9
            println("$temp °F equivalen a $celsius °C")
        }
        else -> println("Opción no válida.")
    }
    println()
}

// EJERCICIO 10: Resumen Final (Integrador)
fun ejercicio10() {
    println("--- Ejercicio 10: Resumen Final (Integrador) ---")
    print("Ingresa el nombre del estudiante: ")
    val nombreEntrada = readlnOrNull()
    val nombre: String = if (nombreEntrada.isNullOrBlank()) "Sin Nombre" else nombreEntrada

    print("Ingresa la edad: ")
    val edad: Int = readlnOrNull()?.toIntOrNull() ?: 0

    val categoria = when (edad) {
        in 0..17 -> "Menor de Edad"
        in 18..60 -> "Adulto"
        else -> "Adulto Mayor"
    }

    val mensaje = "Resumen -> Estudiante $nombre tiene $edad años y clasifica como: $categoria."
    println("==========================================")
    println(mensaje)
    println("==========================================\n")
}