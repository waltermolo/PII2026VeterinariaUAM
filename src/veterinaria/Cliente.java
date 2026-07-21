/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package veterinaria;

/**
 *
 * @author ON
 */
public class Cliente extends Persona {

    private String identificacion;
    private String telefono;

    public Cliente() {
        super();
        this.identificacion = "";
        this.telefono = "";
    }

    public Cliente(String identificacion, String nombre) {
        super(nombre);
        this.identificacion = identificacion;
        this.telefono = "No Registrado";
    }

    public Cliente(String identificacion, String nombre, String telefono) {
        super(nombre);
        this.identificacion = identificacion;
        this.telefono = telefono;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        if (identificacion == null || identificacion.trim().equals("")) {
            System.out.println("La identificacion no es valida");
        } else {
            this.identificacion = identificacion;
        }
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().equals("")) {
            System.out.println("El telefono no es valido");
        } else {
            this.telefono = telefono;
        }
    }

    @Override
    public String toString() {
        return this.identificacion + " - " + this.nombre + " - " + this.telefono;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("Cliente: " + nombre);
        System.out.println("Identificacion: " + this.identificacion);
        System.out.println("Telefono: " + telefono);
        System.out.println("--------------------------");
    }
}
