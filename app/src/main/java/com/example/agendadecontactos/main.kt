package com.example.agendadecontactos

import android.R

fun main() {
    val agenda = Agenda();
    do
    {
        var opccion: Int
        println("*****MI AGENDA*****")
        println("--Elige una opccion--\n")
        println("1...Anadir Contacto...")
        println("2...Mostrar Contactos...")
        println("3...Buscar Contacto...")
        println("4...Salir...")
        opccion = readln().toInt()
        when (opccion)
        {
            1 ->
            {
                val nombre : String
                val numero : String
                println("ingrese el nombre de la persona:")
                nombre = readln()
                println("Ingrese el numero de ${nombre}")
                numero = readln()
                agenda.agregarContacto(nombre, numero)
                println("se agrego correctamente\nprecione ENTER para continuar")
                readln()
            }
            2 ->
            {
                agenda.mostrar()
                println("precione ENTER para continuar")
                readln()
            }
            3->
            {
                val nombre : String
                val numero : String
                println("ingrese el nombre de la persona:")
                nombre = readln()
                println(agenda.buscarContacto(nombre))
                println("precione ENTER para continuar")
                readln()
            }
            else -> println("elige una opccion del menu!!!!!!!!!!!!!!!!!!!!!!!!!")
        }
    } while (opccion != 4)
    println("bye bye")
}