package ejercicios

fun ejecutarBloque4() {

    println("\n-BLOQUE 4: CICLOS Y BUCLES-")


    // CONTEO SIMPLE
    println("\nEjercicio 1: Conteo Simple")

    for (i in 1..10) {
        println(i)
    }


    // CUENTA REGRESIVA
    println("\nEjercicio 2: Cuenta Regresiva")

    for (i in 10 downTo 1) {
        println(i)
    }


    //SALTOS DE 3
    println("\nEjercicio 3: Saltos de 3")

    for (i in 1..20 step 3) {
        println(i)
    }


    //WHILE INFINITOS
    println("\nEjercicio 4: While")

    var energia = 5

    while (energia > 0) {
        println("Tengo energía: $energia")
        energia--
    }

    println("Sin energía")


    //DO WHILES
    println("\nEjercicio 5: Do While")

    var contrasena = ""
    var intentos = 0

    do {
        intentos++

        if (intentos == 1) {
            contrasena = "1111"
        } else if (intentos == 2) {
            contrasena = "0000"
        } else {
            contrasena = "1234"
        }

        println("Contraseña ingresada: $contrasena")

    } while (contrasena != "1234")

    println("Acceso permitido")
}