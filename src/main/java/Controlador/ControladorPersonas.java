/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

/**
 *
 * @author Joao Henrique
 */
import java.util.ArrayList;
import java.util.Scanner;
import modelos.Clientes;
import modelos.Empleados;
import modelos.Personas;
import modelos.Vehiculo;


public class ControladorPersonas {

    private ArrayList<Personas> personas;
    private Scanner sc;

    public ControladorPersonas() {
        personas = new ArrayList<>();
        sc = new Scanner(System.in);
    }

    public void iniciar() {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerInt("Opción: ");

            switch (opcion) {
                case 1: darAlta();
                case 2: darBaja();
                case 3: modificar();
                case 4: mostrar();
                case 5: buscarPorNombre();
                case 6: System.out.println("Saliendo...");
                default: System.out.println("Opcion invalida.");
            }
        } while (opcion != 6);
    }

    private void mostrarMenu() {
        System.out.println("--------------Menu------------");
        System.out.println("1) Alta (Empleado / Cliente)");
        System.out.println("2) Baja (por idPersona)");
        System.out.println("3) Modificar (por idPersona)");
        System.out.println("4) Mostrar (por idPersona)");
        System.out.println("5) Buscar (por nombre)");
        System.out.println("6) Salir");
    }

  
    //1. alta
    private void darAlta() {
        System.out.println("Alta:");
        System.out.println("1) Empleados");
        System.out.println("2) Clientes");
        int tipo = leerInt("Tipo: ");

        if (tipo != 1 && tipo != 2) {
            System.out.println("Tipo inválido.");
            return;
        }

        int idPersona = pedirIdPersonaUnico();
        String nombre = leerString("Nombre: ");
        int edad = leerInt("Edad: ");

        // Vehiculo (0:1) opcional
        Vehiculo vehiculo = null;
        String respV = leerString("Tiene Vehiculo? (si/no): ");
        if (respV.equalsIgnoreCase("si")) {
            String matricula = leerString("Matrícula: ");
            String marca = leerString("Marca: ");
            vehiculo = new Vehiculo(matricula, marca);
        }

        if (tipo == 1) {
            int idEmpleado = pedirIdEmpleadoUnico();
            double sueldo = leerDouble("Sueldo: ");

            Empleados e = new Empleados(idPersona, nombre, edad, idEmpleado, sueldo);
            e.setVehiculo(vehiculo);
            personas.add(e);
            System.out.println("Empleado creado");

        } else {
            int idCliente = pedirIdClienteUnico();
            boolean vip = leerBoolean("VIP? (true/false): ");

            Clientes c = new Clientes(idPersona, nombre, edad, idCliente, vip);
            c.setVehiculo(vehiculo);
            personas.add(c);
            System.out.println("Cliente creado ");
        }
    }
    // Baja
    private void darBaja() {
        int id = leerInt("idPersona a eliminar: ");
        Personas p = buscarPorIdPersona(id);

        if (p == null) {
            System.out.println("No existe una persona con ese idPersona.");
            return;
        }

        personas.remove(p);
        System.out.println("Persona eliminada ");
    }


    // MODIFICAR (los IDs)
    private void modificar() {
        int id = leerInt("idPersona a modificar: ");
        Personas p = buscarPorIdPersona(id);

        if (p == null) {
            System.out.println("No existe una persona con ese idPersona.");
            return;
        }

        System.out.println("Actual: " + p);

        String nuevoNombre = leerString("Nuevo nombre (ENTER no cambia): ");
        if (!nuevoNombre.isBlank()) p.setNombre(nuevoNombre);

        String edadStr = leerString("Nueva edad (ENTER no cambia): ");
        if (!edadStr.isBlank()) {
            try {
                int nuevaEdad = Integer.parseInt(edadStr);
                p.setEdad(nuevaEdad);
            } catch (NumberFormatException ex) {
                System.out.println("Edad invalida, no se cambio.");
            }
        }

        // Modificar atributos específicos
        if (p instanceof Empleados) {
            Empleados e = (Empleados) p;
            String sueldoStr = leerString("Nuevo sueldo (ENTER no cambia): ");
            if (!sueldoStr.isBlank()) {
                try {
                    double nuevoSueldo = Double.parseDouble(sueldoStr);
                    e.setSueldo(nuevoSueldo);
                } catch (NumberFormatException ex) {
                    System.out.println("Sueldo inválido, no se cambio.");
                }
            }
        } else if (p instanceof Clientes) {
            Clientes c = (Clientes) p;
            String vipStr = leerString("VIP? true/false (ENTER no cambia): ");
            if (!vipStr.isBlank()) {
                if (vipStr.equalsIgnoreCase("true") || vipStr.equalsIgnoreCase("false")) {
                    c.setVip(Boolean.parseBoolean(vipStr));
                } else {
                    System.out.println("Valor VIP inválido, no se cambió.");
                }
            }
        }

        // Vehiculo (opcional)
        String opV = leerString("Vehiculo: (1) mantener (2) cambiar (3) quitar: ");
        if (opV.equals("2")) {
            String matricula = leerString("Matrícula: ");
            String marca = leerString("Marca: ");
            p.setVehiculo(new Vehiculo(matricula, marca));
        } else if (opV.equals("3")) {
            p.setVehiculo(null);
        }

        System.out.println("Modificado");
    }

    //MOSTRAR
    
    private void mostrar() {
        int id = leerInt("idPersona a mostrar: ");
        Personas p = buscarPorIdPersona(id);

        if (p == null) {
            System.out.println("No existe una persona con ese idPersona.");
            return;
        }
        System.out.println(p);
    }

    // BUSCAR por nombre

    private void buscarPorNombre() {
        String nombre = leerString("Nombre a buscar: ");
        boolean encontrado = false;

        for (Personas p : personas) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                System.out.println(p);
                encontrado = true;
            }
        }

        if (!encontrado) System.out.println("No se encontraron coincidencias.");
    }


    // VALIDACIONES 
    private int pedirIdPersonaUnico() {
        int id;
        do {
            id = leerInt("idPersona: ");
            if (existeIdPersona(id)) System.out.println("Ese idPersona ya existe.");
        } while (existeIdPersona(id));
        return id;
    }

    private int pedirIdEmpleadoUnico() {
        int id;
        do {
            id = leerInt("idEmpleado: ");
            if (existeIdEmpleado(id)) System.out.println("Ese idEmpleado ya existe.");
        } while (existeIdEmpleado(id));
        return id;
    }

    private int pedirIdClienteUnico() {
        int id;
        do {
            id = leerInt("idCliente: ");
            if (existeIdCliente(id)) System.out.println("Ese idCliente ya existe.");
        } while (existeIdCliente(id));
        return id;
    }

    private boolean existeIdPersona(int idPersona) {
        for (Personas p : personas) {
            if (p.getIdPersona() == idPersona) return true;
        }
        return false;
    }

    private boolean existeIdEmpleado(int idEmpleado) {
        for (Personas p : personas) {
            if (p instanceof Empleados) {
                Empleados e = (Empleados) p;
                if (e.getIdEmpleado() == idEmpleado) return true;
            }
        }
        return false;
    }

    private boolean existeIdCliente(int idCliente) {
        for (Personas p : personas) {
            if (p instanceof Clientes) {
                Clientes c = (Clientes) p;
                if (c.getIdCliente() == idCliente) return true;
            }
        }
        return false;
    }

    private Personas buscarPorIdPersona(int idPersona) {
        for (Personas p : personas) {
            if (p.getIdPersona() == idPersona) return p;
        }
        return null;
    }


    // LECTURAS con Scanner 
    private int leerInt(String msg) {
        System.out.print(msg);
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print("Numero invalido. " + msg);
        }
        int n = sc.nextInt();
        sc.nextLine(); // limpiar salto de línea
        return n;
    }

    private double leerDouble(String msg) {
        System.out.print(msg);
        while (!sc.hasNextDouble()) {
            sc.next();
            System.out.print("Numero invalido. " + msg);
        }
        double d = sc.nextDouble();
        sc.nextLine();
        return d;
    }

    private boolean leerBoolean(String msg) {
        System.out.print(msg);
        while (!sc.hasNextBoolean()) {
            sc.next();
            System.out.print("Valor invalido. " + msg);
        }
        boolean b = sc.nextBoolean();
        sc.nextLine();
        return b;
    }

    private String leerString(String msg) {
        System.out.print(msg);
        return sc.nextLine(); 
    }
}
