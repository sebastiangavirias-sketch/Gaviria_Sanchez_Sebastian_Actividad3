
package com.mycompany.sistemacompuwork;

import java.util.Date;

public class ReporteEmpleado {
    private String idReporte;
    private Date fecha;
    private float puntaje;
    private String metrica;

    public ReporteEmpleado(String idReporte, Date fecha, float puntaje, String metrica) {
        this.idReporte = idReporte;
        this.fecha = fecha;
        this.puntaje = puntaje;
        this.metrica = metrica;
    }

    public String calificacionFinal() {
        return (puntaje > 80) ? "Excelente" : "Aceptable";
    }

    public void validarRango() throws Exception {
        if (puntaje < 0 || puntaje > 100) {
            throw new Exception("Puntaje fuera de rango legal.");
        }
    }
}
