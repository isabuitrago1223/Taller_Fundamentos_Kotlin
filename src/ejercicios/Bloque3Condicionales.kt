package ejercicios

fun ejecutarBloque3() {

    println("\n-BLOQUE 3: CONDICIONALES -")


    // MAYORIA DE EDAD
    println("\nEjercicio 1: Mayoría de Edad")

    val edad = 19

    if (edad >= 18) {
        println("Puede votar")
    } else {
        println("No puede votar")
    }


    // IF COMO EXPRESION
    println("\nEjercicio 2: If como Expresión")

    val nota = 4.2

    val resultado = if (nota >= 3.0) "Aprobado" else "Reprobado"

    println("Resultado: $resultado")


    //SEMAFORO
    println("\nEjercicio 3: Semáforo")

    val color = "Rojo"

    when (color) {
        "Rojo" -> println("Pare")
        "Amarillo" -> println("Precaución")
        "Verde" -> println("Siga")
        else -> println("Color no válido")
    }


    // RANGOS EN WHEN
    println("\nEjercicio 4: Temperatura")

    val temperatura = 28

    when {
        temperatura < 15 -> println("Frío")
        temperatura in 15..25 -> println("Templado")
        temperatura > 25 -> println("Calor")
    }


    // VERIFICACION DE TIPO
    println("\nEjercicio 5: Verificación de Tipo")

    val dato: Any = "Medellin"

    when (dato) {
        is String -> println("Es un String")
        is Int -> println("Es un Int")
        else -> println("Tipo desconocido")
    }
}