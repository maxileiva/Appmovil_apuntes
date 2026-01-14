import kotlinx.coroutines.*


fun main()= runBlocking {
    val numeros = arrayOf(1, 4, 2, 6)
    println(numeros[3])

    for (num in numeros) {
        print("$num - ")
    }

    println()
    //listas inmutables
    val frutas = listOf("naranja", "manzana", "pera")

    //listas mutables
    var nombres = mutableListOf("Juan", "maria", "pedro")
    for (name in nombres){
        print("$name - ")
    }
    //agregar elementos nuevos alfinal
    nombres.add("Eugenia")
    println(nombres)
    nombres[0] = "Anacleto"
    println(nombres)

    val u1 = Usuarios(1, "Juan", "Rodriguez", "Cliente")
    println(u1)

    val users: List<Usuarios> = listOf(
        Usuarios(1, "Juan", "Rodriguez", "Cliente"),
        Usuarios(2, "Pedro", "Rodriguez", "Admin"),
        Usuarios(3, "Diego", "Rodriguez", "Gerente"),
        Usuarios(4, "Matias", "Rodriguez", "Cliente")
    )


    val activos = users.filter { it.Activo }

    // it = Mismo objeto dentro de una clase
    //nueva lista usuarios rol cliente

    val clientes = users.filter { it.rol == "Cliente"}

    //lista por campo especifico

    val ordenados = users.sortedBy { it.nombre }

    //elemento especifico si no hay retorno null

    val us = users.find { it.id == 4 }



    //main no puede hacer cosas con delay o corutinas,
    // se le agrega = runBlocking al lado de main para que se puedan generar funciones
    // a la vez como coorutinas


    //comandos para DELAY

    val job = launch {
        delay(5000)
        println("He esperado 5 seg para mostrar este mensaje")
    }
    job.join()









}