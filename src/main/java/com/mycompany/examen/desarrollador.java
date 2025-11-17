/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examen;
/**
 *
 * @author KEVIN
 */
public class desarrollador {

    public desarrollador(String kevin, int par, int par1, String java) {
    }

   
public class Desarrollador extends Empleado implements Reportable {
    private String lenguajeProgramacion;

    public Desarrollador(String nombre, int edad, double salario, int numeroHijos, String lenguajeProgramacion) throws Exception {
        super(nombre, edad, salario, numeroHijos);
        this.lenguajeProgramacion = lenguajeProgramacion;
    }

    @Override
    public double calcularBonificacion() {
        return getNumeroHijos() * 20;
    }

    @Override
    public String generarReporte() {
        return "Desarrollador: " + getNombre() +
               ", Lenguaje: " + lenguajeProgramacion +
               ", Bonificación: " + calcularBonificacion();
    }
}

}
