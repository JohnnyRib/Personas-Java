/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author Joao Henrique
 */

 public class Empleados extends Personas {

    private int idEmpleado;
    private double sueldo;

    public Empleados(int idPersona, String nombre, int edad, int idEmpleado, double sueldo) {
        super(idPersona, nombre, edad);
        this.idEmpleado = idEmpleado;
        this.sueldo = sueldo;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    // (normalmente NO se cambia el idEmpleado en modificar)
    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    @Override
    public String toString() {
        return "Empleados{" + super.toString() +
                ", idEmpleado=" + idEmpleado +
                ", sueldo=" + sueldo +
                "}";
    }
}