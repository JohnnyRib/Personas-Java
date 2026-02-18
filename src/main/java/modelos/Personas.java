/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author Joao Henrique
 */
public class Personas {

    private int idPersona;
    private String nombre;
    private int edad;

    // Relación 0:1 unidireccional con Vehiculo
    private Vehiculo vehiculo; // puede ser null

    public Personas(int idPersona, String nombre, int edad) {
        this.idPersona = idPersona;
        this.nombre = nombre;
        this.edad = edad;
        this.vehiculo = null;
    }

    public int getIdPersona() {
        return idPersona;
    }

    // (normalmente NO se cambia el idPersona en modificar)
    public void setIdPersona(int idPersona) {
        this.idPersona = idPersona;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    @Override
    public String toString() {
        String base = "Personas{idPersona=" + idPersona +
                ", nombre='" + nombre + '\'' +
                ", edad=" + edad;

        if (vehiculo != null) base += ", " + vehiculo;
        base += "}";
        return base;
    }
}

