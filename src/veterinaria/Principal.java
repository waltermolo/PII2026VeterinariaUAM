/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package veterinaria;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/**
 *
 * @author ON
 */
public class Principal {

    public static void main(String[] args) {

        Cliente cliente1 = new Cliente(
                "111111111",
                "Ronaldo",
                "77777777"
        );

        Cliente cliente2 = new Cliente(
                "222222222",
                "Carlos Mora"
        );

        Cliente cliente3 = new Cliente(
                "333333333",
                "Ana Perez",
                "88888888"
        );

        Veterinario veterinario1 = new Veterinario(
                "V001",
                "Dr. Luis Vargas",
                "Medicina general"
        );

        Veterinario veterinario2 = new Veterinario(
                "V002",
                "Dra. Maria Lopez",
                "Cirugia"
        );

        Mascota mascota1 = new Mascota(
                "Luna",
                "Perro",
                5,
                25.5,
                cliente1
        );

        Mascota mascota2 = new Mascota(
                "Goku",
                "Loro",
                2,
                1.2,
                cliente2
        );

        Mascota mascota3 = new Mascota(
                "Luffy",
                "Gato",
                3,
                4.8,
                cliente3
        );

        Consulta consulta1 = new Consulta(
                "10/06/2026",
                "Control general",
                mascota1,
                veterinario1,
                15000
        );

        Consulta consulta2 = new Consulta(
                "11/06/2026",
                "Vacunacion",
                mascota2,
                veterinario2,
                12000
        );

        consulta2.actualizarCosto(
                13500,
                "Vacunacion y desparasitacion"
        );

        Repositorio<Cliente> repoClientes = new Repositorio<Cliente>();
        Repositorio<Veterinario> repoVeterinarios = new Repositorio<Veterinario>();
        Repositorio<Mascota> repoMascotas = new Repositorio<Mascota>();
        Repositorio<Consulta> repoConsultas = new Repositorio<Consulta>();

        repoClientes.agregar(cliente1);
        repoClientes.agregar(cliente2);
        repoClientes.agregar(cliente3);

        repoVeterinarios.agregar(veterinario1);
        repoVeterinarios.agregar(veterinario2);

        repoMascotas.agregar(mascota1);
        repoMascotas.agregar(mascota2);
        repoMascotas.agregar(mascota3);

        repoConsultas.agregar(consulta1);
        repoConsultas.agregar(consulta2);

        System.out.println("CLIENTES");
        System.out.println("========");
        Utilidades.mostrarTodos(repoClientes.obtenerTodos());

        System.out.println("VETERINARIOS");
        System.out.println("============");
        Utilidades.mostrarTodos(repoVeterinarios.obtenerTodos());

        System.out.println("MASCOTAS");
        System.out.println("========");
        Utilidades.mostrarTodos(repoMascotas.obtenerTodos());

        System.out.println("CONSULTAS");
        System.out.println("=========");
        Utilidades.mostrarTodos(repoConsultas.obtenerTodos());

        ArrayList<Resumible> elementosResumibles = new ArrayList<Resumible>();

        elementosResumibles.add(cliente1);
        elementosResumibles.add(veterinario1);
        elementosResumibles.add(mascota1);
        elementosResumibles.add(consulta1);

        System.out.println("ELEMENTOS RESUMIBLES");
        System.out.println("====================");

        /*for (int i = 0; i < elementosResumibles.size(); i++) {
            elementosResumibles.get(i).mostrarResumen();
        }*/
        Utilidades.mostrarTodos(elementosResumibles);

        System.out.println("CANTIDADES EN REPOSITORIOS");
        System.out.println("==========================");
        System.out.println("Clientes registrados: " + repoClientes.contar());
        System.out.println("Veterinarios registrados: " + repoVeterinarios.contar());
        System.out.println("Mascotas registradas: " + repoMascotas.contar());
        System.out.println("Consultas registradas: " + repoConsultas.contar());

        Mascota mascotaMayorPeso = Utilidades.obtenerMayor(repoMascotas.obtenerTodos());

        System.out.println("MASCOTA CON MAYOR PESO");
        System.out.println("==========================");

        if (mascotaMayorPeso != null) {
            mascotaMayorPeso.mostrarResumen();
        } else {
            System.out.println("No hay mascostas registradas");
        }

        Collections.sort(repoMascotas.obtenerTodos(), new ComparadorMascotaPorNombre());

        System.out.println("MASCOTAS ORDENADAS POR NOMBRE");
        System.out.println("==========================");
        Utilidades.mostrarTodos(repoMascotas.obtenerTodos());

        System.out.println("RECORRIDO CON ITERADOR POR LAS MASCOTAS");
        System.out.println("==========================");
        Iterator<Mascota> iterador = repoMascotas.obtenerTodos().iterator();

        while (iterador.hasNext()) {
            Mascota mascota = iterador.next();
            System.out.println("Iterador: " + mascota.getNombre());
        }

        System.out.println("CLONACION DE MASCOTA");
        System.out.println("====================");

        Mascota copiaMascota = mascota1.clone();

        System.out.println("¿Es el mismo objeto?");
        System.out.println(mascota1 == copiaMascota);

        System.out.println("¿Tienen el mismo dueño?");
        System.out.println(mascota1.getDuenio() == copiaMascota.getDuenio());

        System.out.println("Mascota original:");
        mascota1.mostrarResumen();

        System.out.println("Mascota clonada:");
        copiaMascota.mostrarResumen();

        System.out.println("CLONACION DE CONSULTA");
        System.out.println("=====================");

        Consulta copiaConsulta = consulta1.clone();
        copiaConsulta.setCosto(16000);

        System.out.println("¿Es la misma consulta?");
        System.out.println(consulta1 == copiaConsulta);

        System.out.println("¿Tienen la misma mascota?");
        System.out.println(consulta1.getMascota() == copiaConsulta.getMascota());

        System.out.println("Consulta original:");
        consulta1.mostrarResumen();

        System.out.println("Consulta clonada:");
        copiaConsulta.mostrarResumen();

        System.out.println("COPIA PROFUNDA DE MASCOTA");
        System.out.println("=========================");

        Mascota copiaProfunda = mascota1.copiaProfunda();

        System.out.println("¿Es la misma mascota?");
        System.out.println(mascota1 == copiaProfunda);

        System.out.println("¿Tienen el mismo dueño?");
        System.out.println(mascota1.getDuenio() == copiaProfunda.getDuenio());

        System.out.println("CRUD EN MEMORIA - LISTAR CLIENTES");
        System.out.println("=========================");
        repoClientes.listar();
        System.out.println("CRUD EN MEMORIA - LISTAR VETERINARIOS");
        System.out.println("=========================");
        repoVeterinarios.listar();
        System.out.println("CRUD EN MEMORIA - LISTAR MASCOTAS");
        System.out.println("=========================");
        repoMascotas.listar();
        System.out.println("CRUD EN MEMORIA - LISTAR CONSULTAS");
        System.out.println("=========================");
        repoConsultas.listar();

        System.out.println("CRUD EN MEMORIA - OBTENER MASCOTA");
        System.out.println("=========================");
        Mascota mascotaEncontrada = repoMascotas.obtener(0).copiaProfunda();

        if (mascotaEncontrada != null) {
            System.out.println("Mascota encontrada en la posicion 0 es:");
            mascotaEncontrada.mostrarResumen();

            System.out.println("CRUD EN MEMORIA - ACTUALIZAR MASCOTA");
            System.out.println("=========================");
            mascotaEncontrada.setNombre("Goku SS3");
            boolean actualizo = repoMascotas.actualizar(0, mascotaEncontrada);

            if (actualizo) {
                System.out.println("Mascota actualizada correctamente");
            } else {
                System.out.println("No se pudo actualizar la mascota");
            }
        } else {
            System.out.println("No existe mascota encontrada en esa posicion");
        }
        
        
        System.out.println("CRUD EN MEMORIA - ELIMINAR MASCOTA");
        System.out.println("=========================");
        
        boolean elimino = repoMascotas.eliminar(1);
        if(elimino){
            System.out.println("Mascota eliminada correctamente");
        }else{
            System.out.println("No se pudo eliminar la mascota");
        }

    }
}

//CRUD
//CREATE
//READ -> leer -> listar -> obtener -> buscar
//UPDATE
//DELETE
