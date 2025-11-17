/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examen;
/**
 *
 * @author KEVIN
 */


public class Gerente extends Empleado implements Reportable {
    private int numeroEquipos;

    public Gerente(String nombre, int edad, int numeroHijos, String numeroEquipos) throws Exception {
        super(nombre, edad, salario, numeroHijos);
        this.numeroEquipos = numeroEquipos;
    }

    @Override
    public double calcularBonificacion() {
        return getNumeroHijos() * 10;
    }

    @Override
    public String generarReporte() {
        return "Gerente: " + getNombre() +
               ", Equipos a cargo: " + numeroEquipos +
               ", Bonificación:" + calcularBonificacion();
    }
}
    