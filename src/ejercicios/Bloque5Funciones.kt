package ejercicios

fun ejecutarBloque5() {

    println("\n-BLOQUE 5: FUNCIONES Y PARÁMETROS-")


    //SALUDO PERSONALIZADO
    println("\nEjercicio 1: Saludo Personalizado")

    val saludo = saludar("Isabella")
    println(saludo)


    //SUMA EXPRES
    println("\nEjercicio 2: Suma Exprés")

    println("Resultado suma: ${sumar(10, 5)}")


    //PARAMETRO POR DEFECTO
    println("\nEjercicio 3: Parámetro por Defecto")

    crearRectangulo(20, 15)


    //ARGUMENTOS NOMBRADOS
    println("\nEjercicio 4: Argumentos Nombrados")

    crearRectangulo(ancho = 30)


    //CONVERSOR
    println("\nEjercicio 5: Conversor")

    val pesos = convertirAPesosColombianos(50.0)
    println("50 dólares equivalen a $pesos pesos colombianos")
}


// FUNCION SALUDO
fun saludar(nombre: String): String {
    return "Hola $nombre, bienvenida al curso de Kotlin"
}


// FUNCION A UNA SOLA LINEA
fun sumar(a: Int, b: Int): Int = a + b


// PARAMETRO POR DEFECTO
fun crearRectangulo(ancho: Int, alto: Int = 10) {
    println("Rectángulo creado -> Ancho: $ancho | Alto: $alto")
}


//CONVERSOR DE DOLARES A PESOS COLOMBIANOS
fun convertirAPesosColombianos(dolares: Double): Double {
    val tasaCambio = 4000
    return dolares * tasaCambio
}

