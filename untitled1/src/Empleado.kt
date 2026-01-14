class Empleado(nombre: String, rut: String, apellido: String, var cargo: String):
    Persona(nombre,rut,apellido), Bono {

    fun trabajar(){
        println("Estoy trabajando")
    }

    override fun hablar() {
        println("hola soy un empleado sin paga")
    }

    override fun calculoSueldo(): Int {
        return 10000
    }
    override fun calculoBono(ventas: Int){
        var bono = ventas * 100
        print("el bono es: $bono")

    }















}


