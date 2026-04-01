package com.mycompany.sistemacompuwork;

import java.util.Date;

public class EmpleadoPermanente extends Empleado {
    private double prestaciones;
    private double deducciones;
    private double otrosIngresos;

    public EmpleadoPermanente(String id, String nom, Date fecha, double base, double prest, double deduc, double otros) {
        super(id, nom, fecha, base);
        this.prestaciones = prest;
        this.deducciones = deduc;
        this.otrosIngresos = otros;
    }

    @Override
    public double calcularSueldo() {
        return salarioBase + prestaciones + otrosIngresos - deducciones;
    }

    public void calcularPrestaciones() {
        System.out.println("Procesando prestaciones sociales...");
    }
}
