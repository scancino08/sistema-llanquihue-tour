package app;

import model.Cliente;
import model.Direccion;
import model.Empleado;
import model.GuiaTuristico;

public class Main {

    public static void main(String[] args) {

        System.out.println("===========================================");
        System.out.println("   SISTEMA LLANQUIHUE TOUR - INICIO");
        System.out.println("===========================================\n");

        // --- DIRECCIONES (composición) ---
        Direccion dirCliente1  = new Direccion("Av. Los Notros", "123", "Puerto Montt", "Región de Los Lagos");
        Direccion dirCliente2  = new Direccion("Calle Los Volcanes", "456", "Osorno", "Región de Los Lagos");
        Direccion dirEmpleado  = new Direccion("Pasaje Las Araucarias", "789", "Llanquihue", "Región de Los Lagos");
        Direccion dirGuia      = new Direccion("Camino Lago Llanquihue", "321", "Frutillar", "Región de Los Lagos");

        // --- CLIENTES ---
        Cliente cliente1 = new Cliente(
                "12.345.678-9", "Valentina", "Rojas", "+56 9 1111 2222",
                "valentina.rojas@gmail.com", dirCliente1, "Chilena", 3
        );

        Cliente cliente2 = new Cliente(
                "98.765.432-1", "James", "Miller", "+56 9 3333 4444",
                "james.miller@outlook.com", dirCliente2, "Estadounidense", 1
        );

        // --- EMPLEADO ADMINISTRATIVO ---
        Empleado empleado1 = new Empleado(
                "11.222.333-4", "Catalina", "Vargas", "+56 9 5555 6666",
                "catalina.vargas@llanquihuetour.cl", dirEmpleado,
                "Coordinadora de Operaciones", 950000, "2021-03-15"
        );

        // --- GUÍA TURÍSTICO ---
        GuiaTuristico guia1 = new GuiaTuristico(
                "22.333.444-5", "Rodrigo", "Soto", "+56 9 7777 8888",
                "rodrigo.soto@llanquihuetour.cl", dirGuia,
                820000, "2019-11-01",
                "Español / Inglés", "Rutas lacustres y gastronomía local"
        );

        // --- MOSTRAR INFORMACIÓN ---
        System.out.println(">>> CLIENTES REGISTRADOS <<<\n");
        System.out.println(cliente1);
        System.out.println();
        System.out.println(cliente2);

        System.out.println("\n>>> PERSONAL DE LA AGENCIA <<<\n");
        System.out.println(empleado1);
        System.out.println();
        System.out.println(guia1);

        System.out.println("\n===========================================");
        System.out.println("   SISTEMA INICIALIZADO CORRECTAMENTE");
        System.out.println("===========================================");
    }
}
