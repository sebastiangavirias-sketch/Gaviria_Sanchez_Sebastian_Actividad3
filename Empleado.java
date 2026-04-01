package com.mycompany.sistemacompuwork;

import java.util.Date;

public abstract class Empleado {
    
    private String idEmpleado;
    private String nombre;
    private Date fechaIngreso;
    protected double salarioBase;

    public Empleado(String idEmpleado, String nombre, Date fechaIngreso, double salarioBase) {
        this.idEmpleado = idEmpleado;
        this.nombre = nombre;
        this.fechaIngreso = fechaIngreso;
        this.salarioBase = salarioBase;
    }

    public Empleado(String idEmpleado, String nombre) {
        this(idEmpleado, nombre, new Date(), 1300000);
    }

    public abstract double calcularSueldo();
    
    public void calcularDesempeño() {
        System.out.println("Calculando métricas generales para: " + nombre);
    }

    public String getNombre() { 
        return nombre; 
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    @Override
    public String toString() {
        return "ID: " + idEmpleado + " | Nombre: " + nombre;
    }
}
