//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val persona1 = Persona("juan", "12.540.378-2", "Rodriguez")
    persona1.hablar()
    println(persona1.nombre)
    println("Rut: ${persona1.rut} - Nombre: ${persona1.nombre} ${persona1.apellido}")
    val empleado1 = Empleado("pedro", "12345678-9", "rodriguez", "gerente")
    println(empleado1.nombre)
    empleado1.hablar()



    //Control de excepciones
   /* println("Ingrese un numero: ")
    var num: Int = readln().toString().toInt()
    println("su numero es: $num") */

    while (true) {
        try {
            println("Ingrese un numero: ")
            var num: Int = readln().toString().toInt()
            println("su numero es: $num")

            break
        } catch (e: Exception) {
            println("debe ingresar un numero")
        }
        println("no se cae la app")
    }



















}


