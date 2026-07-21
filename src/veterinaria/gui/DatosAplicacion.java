package veterinaria.gui;

import veterinaria.Cliente;
import veterinaria.Consulta;
import veterinaria.Mascota;
import veterinaria.Repositorio;
import veterinaria.Veterinario;

public final class DatosAplicacion {

    public static final Repositorio<Cliente> CLIENTES
            = new Repositorio<Cliente>();

    public static final Repositorio<Veterinario> VETERINARIOS
            = new Repositorio<Veterinario>();

    public static final Repositorio<Mascota> MASCOTAS
            = new Repositorio<Mascota>();

    public static final Repositorio<Consulta> CONSULTAS
            = new Repositorio<Consulta>();

    private static boolean datosCargados = false;

    private DatosAplicacion() {
    }

    public static void cargarDatosIniciales() {

        if (datosCargados) {
            return;
        }

        Cliente cliente1 = new Cliente(
                "111111111",
                "Cristiano Ronaldo",
                "77777777"
        );

        Cliente cliente2 = new Cliente(
                "222222222",
                "Carlos Mora",
                "88888888"
        );

        /*
         * El constructor actual recibe:
         * codigo, especialidad, nombre.
         */
        Veterinario veterinario1 = new Veterinario(
                "V001",
                "Medicina general",
                "Dr. Luis Vargas"
        );

        Veterinario veterinario2 = new Veterinario(
                "V002",
                "Cirugia",
                "Dra. Maria Lopez"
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

        Consulta consulta1 = new Consulta(
                "15/07/2026",
                "Control general",
                mascota1,
                veterinario1,
                15000
        );

        CLIENTES.agregar(cliente1);
        CLIENTES.agregar(cliente2);

        VETERINARIOS.agregar(veterinario1);
        VETERINARIOS.agregar(veterinario2);

        MASCOTAS.agregar(mascota1);
        MASCOTAS.agregar(mascota2);

        CONSULTAS.agregar(consulta1);

        datosCargados = true;
    }
}