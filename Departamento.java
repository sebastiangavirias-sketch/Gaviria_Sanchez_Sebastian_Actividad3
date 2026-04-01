
package com.mycompany.sistemacompuwork;

import java.util.*;

public class Departamento {
    private String idDepartamento;
    private String nombreDepartamento;
    private String ubicacion;
    private List<Empleado> listaEmpleados;

    public Departamento(String id, String nombre, String ubicacion) {
        this.idDepartamento = id;
        this.nombreDepartamento = nombre;
        this.ubicacion = ubicacion;
        this.listaEmpleados = new ArrayList<>();
    }

    
    public void agregarEmpleado(Empleado e) throws Exception {
        if (e == null) throw new Exception("No se puede cargar un empleado inexistente.");
        this.listaEmpleados.add(e);
    }

    public void eliminarEmpleado(String id) {
        listaEmpleados.removeIf(emp -> emp.getNombre().equals(id));
    }
    public String getNombreDepartamento() {
    return nombreDepartamento;
}
    
    public void mostrarEmpleados() {
        System.out.println("\n=== REPORTE DE DEPARTAMENTO: " + nombreDepartamento + " ===");
        if (listaEmpleados.isEmpty()) {
            System.out.println("No hay empleados en este departamento.");
        } else {
            for (Empleado e : listaEmpleados) {
                System.out.println("ID: " + e.getIdEmpleado() + " | Nombre: " + e.getNombre() + " | Sueldo: $" + e.calcularSueldo());
            }
        }
        System.out.println("============================================\n");
    }

    public String getIdDepartamento() { 
        return idDepartamento; 
    }

    public List<Empleado> getListaEmpleados() { 
        return listaEmpleados; 
    }

  // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }



