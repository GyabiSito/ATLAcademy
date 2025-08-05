package org.example;

import org.junit.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ConcesionariaTest {
    Concesionaria concesionaria = new Concesionaria();
    Cliente clienteMenor24 = new Cliente("Henry", "Garcia", "h@gmail.com", 2004);

    @Test
    public void obtenerAutosConDescuentoParaMenoresDe24() {
        //Given
        Cliente clienteMenor24 = new Cliente("Henry", "Garcia", "h@gmail.com", 2004);
        Cliente clienteMayor24 = new Cliente("Henry", "Garcia", "h@gmail.com", 1999);
        //When
        List<Automovil> menor = concesionaria.mostrarAutosDisponiblesSegunLaEdad(clienteMenor24.getAnioNacimiento());
        List<Automovil> mayor = concesionaria.mostrarAutosDisponiblesSegunLaEdad(clienteMayor24.getAnioNacimiento());

        //Then
        assertTrue(menor.get(0).getPrecio() < mayor.get(0).getPrecio(), "El precio con descuento es" + menor.get(0).getPrecio() + "El precio sin descuento es" + mayor.get(0).getPrecio());
    }
}