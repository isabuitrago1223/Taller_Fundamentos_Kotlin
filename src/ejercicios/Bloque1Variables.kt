package ejercicios

object Constants {
    const val VELOCIDAD_LUZ = 299792458
}

fun ejecutarBloque1() {

    println("\n-BLOQUE 1: VARIABLES Y TIPOS-")


    // 1. Perfil de usuario
    println("\nEjercicio 1: Perfil de Usuario")

    val nombre = "Isabella"
    var ciudad = "Medellin"

    println("Nombre: $nombre")
    println("Ciudad actual: $ciudad")

    ciudad = "Bello"

    println("Nueva ciudad: $ciudad")


    // 2. Calculadora de años
    println("\nEjercicio 2: Calculadora de Años")

    val anioNacimiento = 2007
    val anioActual = 2026
    val edad = anioActual - anioNacimiento

    println("Edad aproximada: $edad años")


    // 3. Tipos explícitos
    println("\nEjercicio 3: Tipos Explícitos")

    val precioCarro: Double = 95000000.50
    val pesoNaranja: Float = 0.45f
    val poblacionColombia: Long = 52000000L

    println("Precio carro: $precioCarro")
    println("Peso naranja: $pesoNaranja kg")
    println("Población Colombia: $poblacionColombia")


    // 4. Inferencia
    println("\nEjercicio 4: Inferencia")

    val estaLloviendo = true

    println("¿Está lloviendo en Medellín?: $estaLloviendo")


    // 5. Constantes reales
    println("\nEjercicio 5: Constantes Reales")

    println("Velocidad de la luz: ${Constants.VELOCIDAD_LUZ} m/s")
}