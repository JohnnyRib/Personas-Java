/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import java.util.Date;

/**
 *
 * @author Joao Henrique
 */
public class Clientes extends Personas {

    private int idCliente;
    private boolean vip;

    public Clientes(int idPersona, String nombre, int edad, int idCliente, boolean vip) {
        super(idPersona, nombre, edad);
        this.idCliente = idCliente;
        this.vip = vip;
    }

    public int getIdCliente() {
        return idCliente;
    }

    // (normalmente NO se cambia el idCliente en modificar)
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public boolean isVip() {
        return vip;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }

    @Override
    public String toString() {
        return "Clientes{" + super.toString() +
                ", idCliente=" + idCliente +
                ", vip=" + vip +
                "}";
    }
}