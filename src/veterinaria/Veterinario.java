/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package veterinaria;

/**
 *
 * @author ON
 */
public class Veterinario extends Persona {

    private String codigo;
    private String especialidad;

    public Veterinario() {
        super();
        this.codigo = "";
        this.especialidad = "No registrada";
    }

    public Veterinario(String codigo, String nombre) {
        super(nombre);
        this.codigo = codigo;
        this.especialidad = "General";
    }

    public Veterinario(String codigo, String nombre, String especialidad) {
        super(nombre);
        this.codigo = codigo;
        this.especialidad = especialidad;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().equals("")) {
            System.out.println("El codigo del veterinario es invalido");
        } else {
            this.codigo = codigo;
        }
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        if (especialidad == null || especialidad.trim().equals("")) {
            System.out.println("La especialidad del veterinario es invalida");
        } else {
            this.especialidad = especialidad;
        }
    }

    @Override
    public void mostrarResumen() {
        System.out.println("Veterinario: " + nombre);
        System.out.println("Codigo: " + codigo);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("-------------------------");
    }

    @Override
    public String toString() {
        return "Veterinario{" + "codigo=" + codigo + ", nombre=" + this.nombre  + ", especialidad=" + especialidad + '}';
    }
    
    

}
