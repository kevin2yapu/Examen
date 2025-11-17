/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.examen;

/**
 *
 * @author KEVIN
 */
    abstract class Empleado {
    private String nombre;
    private int edad;
    private double salario;
    private int numeroHijos;

    public Empleado() {
        contadorEmpleados++;
         
    }

            
    private static int contadorEmpleados = 0;

    public Empleado(String nombre, int edad, double salario, int numeroHijos) throws Exception {
        if (salario < 0) throw new Exception("El salario no puede ser negativo");
        this.nombre = nombre;
        this.edad = edad;
        this.salario = salario;
        this.numeroHijos = numeroHijos;
    }
    
     public abstract double calcularBonificacion();

    public static int getTotalEmpleados() { return contadorEmpleados; }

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

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public int getNumeroHijos() {
        return numeroHijos;
    }

    public void setNumeroHijos(int numeroHijos) {
        this.numeroHijos = numeroHijos;
    }

    public static int getContadorEmpleados() {
        return contadorEmpleados;
    }

    public static void setContadorEmpleados(int contadorEmpleados) {
        Empleado.contadorEmpleados = contadorEmpleados;
    }
       
                
    }
    
