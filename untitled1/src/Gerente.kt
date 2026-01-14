class Gerente(nombre: String,
              rut: String,
              apellido: String,
              var departamento: String,
              var Sueldo: Int):
    Persona(nombre,rut,apellido)
{
    override fun hablar() {
        println("Soy gerente!")
    }



}