package com.example.agendadecontactos

import android.R

class Agenda
{
    private var contactos = mutableListOf<contacto>();

    fun agregarContacto(nombre : String, telefono : String)
    {
        var contacto = mutableListOf<String>()
        val contac = contacto(nombre,telefono)
        contactos.add(contac)
    }
    fun mostrar()
    {
        println(contactos)
    }
    fun buscarContacto(nombre : String) : String
    {
        for (i in 1 .. contactos.size)
        {
            if(nombre == contactos[i-1].nombre)
            {
                return ("contacto ${i}: ${contactos[i-1]}")
            }
        }
        return "no hay"
    }
}