/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package veterinaria;

/**
 *
 * @author ON
 */
public class Consulta implements Resumible, Cloneable{

    private String fecha;
    private String motivo;
    private Mascota mascota;
    private Veterinario veterinario;
    private double costo;

    public Consulta() {
        this.fecha = "Sin fecha";
        this.motivo = "Sin motivo";
        this.mascota = null;
        this.veterinario = null;
        this.costo = 0.0;
    }

    public Consulta(String fecha, Mascota mascota) {
        this.fecha = fecha;
        this.motivo = "Consulta general";
        this.mascota = mascota;
        this.veterinario = null;
        this.costo = 0.0;
    }

    public Consulta(String fecha, String motivo, Mascota mascota, double costo) {
        this.fecha = fecha;
        this.motivo = motivo;
        this.mascota = mascota;
        this.veterinario = null;
        this.costo = costo;
    }

    public Consulta(String fecha, String motivo, Mascota mascota, Veterinario veterinario, double costo) {
        this.fecha = fecha;
        this.motivo = motivo;
        this.mascota = mascota;
        this.veterinario = veterinario;
        this.costo = costo;
    }
    
    
    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public Mascota getMascota() {
        return mascota;
    }

    public void setMascota(Mascota mascota) {
        this.mascota = mascota;
    }

    public Veterinario getVeterinario() {
        return veterinario;
    }

    public void setVeterinario(Veterinario veterinario) {
        this.veterinario = veterinario;
    }
    

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        if (costo < 0) {
            System.out.println("El costo no puede ser negativo");
        }else{
            this.costo = costo;
        }
    }
    
    public void actualizarCosto(double costo){
        setCosto(costo);
    }
    
    public void actualizarCosto(double costo, String motivo){
        setCosto(costo);
        if(motivo == null || motivo.trim().equals("")){
            System.out.println("El motivo es invalido");
        } else {
            this.motivo = motivo;
        }
    }
    
    @Override
    public void mostrarResumen(){
        System.out.println("Fecha: " + fecha);
        System.out.println("Motivo: " + motivo);
        
        if(mascota != null){
            mascota.mostrarResumen();
        } else {
            System.out.println("Mascota: No registrada");
        }
        
        if(veterinario != null){
            veterinario.mostrarResumen();
        } else {
            System.out.println("Veterinario: No registrado");
        }
        
        System.out.printf("Costo: %.2f%n", costo);
        System.out.println("-----------------------------");
    }
    
    @Override
    public Consulta clone() {
        try {
            return (Consulta) super.clone();
        } catch (CloneNotSupportedException ex) {
            return null;
        }
    }
}
