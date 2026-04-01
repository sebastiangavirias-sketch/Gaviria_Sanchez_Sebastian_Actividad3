
package com.mycompany.sistemacompuwork;

import java.util.Date;

public class EmpleadoTemporal extends Empleado {
    private Date finContrato;
    private String agenciaVinculacion;

    public EmpleadoTemporal(String id, String nom, Date fecha, double base, Date fin, String agencia) {
        super(id, nom, fecha, base);
        this.finContrato = fin;
        this.agenciaVinculacion = agencia;
    }

    @Override
    public double calcularSueldo() {
        return salarioBase;
    }

    public void renovarContrato() {
        System.out.println("Contrato renovado a traves de: " + agenciaVinculacion);
    }
}
