/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.examen;

/**
 *
 * @author KEVIN
 */
public class Evaluacion {

    public static void main(String[] args) {
            desarrollador d = new desarrollador("Kevin", 1500, 2, "Java");
            Gerente g = new Gerente("Ana", 2500, 3,"Python" );
           

            System.out.println(d.generarReporte());
            System.out.println(g.generarReporte());
            System.out.println("Total empleados: " + Empleado.getTotalEmpleados());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
    }
}