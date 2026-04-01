package com.mycompany.sistemacompuwork;

import javax.swing.JOptionPane;
import java.util.Date;

public class SistemaCompuWork {
    public static void main(String[] args) {
        Departamento depto = new Departamento("RH-01", "Recursos Humanos", "Sede Principal");

        int opcion = 0;
        do {
            try {
                String menu = "=== SISTEMA COMPUWORK ===\n" +
                              "Departamento: " + depto.getNombreDepartamento() + "\n\n" +
                              "1. Registrar Empleado Permanente\n" +
                              "2. Registrar Empleado Temporal\n" +
                              "3. Ver Reporte de Departamento (Consola)\n" +
                              "4. Eliminar Empleado\n" +
                              "5. Salir\n\n" +
                              "Seleccione una opción:";

                String input = JOptionPane.showInputDialog(menu);
                if (input == null) break; 
                opcion = Integer.parseInt(input);

                switch (opcion) {
                    case 1:
                        String idP = JOptionPane.showInputDialog("ID del Empleado:");
                        String nomP = JOptionPane.showInputDialog("Nombre:");
                        double baseP = Double.parseDouble(JOptionPane.showInputDialog("Salario Base:"));
                        double prest = Double.parseDouble(JOptionPane.showInputDialog("Prestaciones:"));
                        double deduc = Double.parseDouble(JOptionPane.showInputDialog("Deducciones:"));
                        
                        EmpleadoPermanente ep = new EmpleadoPermanente(idP, nomP, new Date(), baseP, prest, deduc, 0);
                        depto.agregarEmpleado(ep);
                        JOptionPane.showMessageDialog(null, "Empleado Permanente registrado.");
                        break;

                    case 2:
                        String idT = JOptionPane.showInputDialog("ID del Empleado:");
                        String nomT = JOptionPane.showInputDialog("Nombre:");
                        double baseT = Double.parseDouble(JOptionPane.showInputDialog("Salario Base:"));
                        String agencia = JOptionPane.showInputDialog("Agencia de Vinculación:");
                        
                        EmpleadoTemporal et = new EmpleadoTemporal(idT, nomT, new Date(), baseT, new Date(), agencia);
                        depto.agregarEmpleado(et);
                        JOptionPane.showMessageDialog(null, "Empleado Temporal registrado.");
                        break;

                    case 3:
                        depto.mostrarEmpleados();
                        JOptionPane.showMessageDialog(null, "Reporte generado. Revisa la pestaña 'Output' en NetBeans.");
                        break;

                    case 4:
                        String idEliminar = JOptionPane.showInputDialog("Nombre del empleado a eliminar:");
                        depto.eliminarEmpleado(idEliminar);
                        JOptionPane.showMessageDialog(null, "Proceso de eliminación finalizado.");
                        break;

                    case 5:
                        JOptionPane.showMessageDialog(null, "Cerrando Sistema CompuWork...");
                        break;

                    default:
                        JOptionPane.showMessageDialog(null, "Opción no válida.");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: Revisa que los valores numéricos sean correctos.");
            }
        } while (opcion != 5);
    }
}
