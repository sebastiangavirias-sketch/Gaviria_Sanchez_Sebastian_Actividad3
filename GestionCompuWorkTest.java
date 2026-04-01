package com.mycompany.sistemacompuwork;

import static org.junit.Assert.*;
import org.junit.Test;

public class GestionCompuWorkTest {

    @Test
    public void testValidacionBasica() {

        Departamento d = new Departamento("FIN-001", "Finanzas", "Sede Norte");
        
        assertNotNull("El departamento no debe ser nulo", d);

        assertEquals("Finanzas", d.getNombreDepartamento()); 
    }
}