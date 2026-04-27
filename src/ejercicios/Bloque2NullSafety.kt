package ejercicios

fun ejecutarBloque2() {

    println("\n-BLOQUE 2: NULL SAFETY-")


    // 1. Optional
    println("\nEjercicio 1: Optional")

    val apodo: String? = null

    println("Apodo: $apodo")


    // 2. Operador Elvis
    println("\nEjercicio 2: Operador Elvis")

    val resultadoApodo = apodo ?: "Sin apodo"

    println(resultadoApodo)


    // 3. Llamada segura
    println("\nEjercicio 3: Llamada Segura")

    val ciudad: String? = "Medellin"

    println("Cantidad de letras: ${ciudad?.length}")


    // 4. Uso de let
    println("\nEjercicio 4: Uso de let")

    val correo: String? = "isabella@gmail.com"

    correo?.let {
        println("Correo enviado a $it")
    }


    // 5. Aserción no nula
    println("\nEjercicio 5: Aserción No Nula")

    val universidad: String? = "SENA"

    println("Cantidad de letras: ${universidad!!.length}")
}