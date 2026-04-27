package ejercicios

fun ejecutarBloque6() {

    println("\n-BLOQUE 6: COLECCIONES Y EXTENSIONES-")


    // LISTA DE COMPRAS
    println("\nEjercicio 1: Lista de Compras")

    val productos = mutableListOf("Arroz", "Leche", "Pan")

    productos.add("Huevos")
    productos.removeAt(1)

    println(productos)


    //FILTRO DE PRECIOS
    println("\nEjercicio 2: Filtro de Precios")

    val precios = listOf(20, 75, 40, 100, 30)

    val preciosMenores = precios.filter { it < 50 }

    println(preciosMenores)


    //BUSCADOR
    println("\nEjercicio 3: Buscador")

    val amigos = listOf("Carlos", "Andrea", "Juan", "Ana")

    val encontrado = amigos.find { it.startsWith("A") }

    println("Primer nombre encontrado: $encontrado")


    //EXTENSION DE INT
    println("\nEjercicio 4: Extensión Int")

    val numero = -8

    println("¿Es negativo?: ${numero.esNegativo()}")


    //EXTENSION DE STRING
    println("\nEjercicio 5: Extensión String")

    val texto = "Hola Medellin Kotlin"

    println(texto.quitarEspacios())
}


//EXTENSION PARA INT
fun Int.esNegativo(): Boolean {
    return this < 0
}


// EXTENSION PARA STRING
fun String.quitarEspacios(): String {
    return this.replace(" ", "")
}