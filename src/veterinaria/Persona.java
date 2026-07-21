/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package veterinaria;

/**
 *
 * @author ON
 */
public abstract class Persona implements Resumible{

    protected String nombre;

    public Persona() {
        this.nombre = "Sin Nombre";
    }

    public Persona(String nombre) {
        if (nombre == null || nombre.trim().equals("")) {
            this.nombre = "Sin Nombre";
        } else {
            this.nombre = nombre;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().equals("")) {
            //this.nombre = "Sin Nombre";
            System.out.println("El nombre es invalido");
        } else {
            this.nombre = nombre;
        }
    }
    
}
