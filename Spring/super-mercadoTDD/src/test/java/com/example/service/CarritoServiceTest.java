package com.example.service;

import com.example.model.Oferta;
import com.example.model.Producto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CarritoServiceTest {

    @InjectMocks
    CarritoService carritoService = new CarritoService();

    @Mock
    ProductoService productoService;

    @Mock
    OfertaService ofertaService;

    @Test
    public void aplicarOfertas() {

        //Given
        Producto producto=new Producto(1L,"Azucar",1.5);
        Oferta oferta=new Oferta(1L,"Azucar",50.0,producto.getId());

        when(productoService.obtenerProductoPorId(1L)).thenReturn(producto);
        when(ofertaService.obtenerTodasLasOfertas()).thenReturn(List.of(oferta));

        carritoService.agregarProductoAlCarrito(producto);
        //When
        double totalOfertas=carritoService.calcularTotalConOfertas();

        //Then (el valor debe ser 0.75)
        assertEquals(0.75, totalOfertas,"El valor de la oferta debe ser 0.75");
    }
}