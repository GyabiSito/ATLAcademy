package com.example.service;

import com.example.model.Carrito;
import com.example.model.Producto;
import com.example.model.Oferta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;


@Service
public class CarritoService {


    private final Carrito carrito = new Carrito();
    @Autowired
    private OfertaService ofertaService;
    @Autowired
    private ProductoService productoService;
    private final RestTemplate restTemplate = new RestTemplate();

    public String agregarProductoAlCarrito(Producto producto) {

        String url = "http://localhost:8282/api/productos/"+ producto.getId();
        Producto productoExistente = restTemplate.getForObject(url,Producto.class);

//        Producto productoExistente = productoService.obtenerProductoPorId(producto.getId());
        carrito.getProductos().add(productoExistente);
        return "Producto agregado: " + productoExistente.getNombre();
    }

    public List<Producto> verCarrito() {
        return carrito.getProductos();
    }

    public double calcularTotalConOfertas() {
        double total = 0.0;
        for (Producto producto : carrito.getProductos()) {
            double precioConDescuento = aplicarOfertasSiCorresponde(producto);
            total += precioConDescuento;
        }
        return total;
    }

    private double aplicarOfertasSiCorresponde(Producto producto) {
        // Aquí puedes agregar las ofertas disponibles.
        String url = "http://localhost:8282/api/ofertas";
        ResponseEntity<List<Oferta>> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Oferta>>() {
                });

        List<Oferta> ofertas = response.getBody();

        Optional<Oferta> oferta = ofertas.stream()
                .filter(o -> o.getProductoId().equals(producto.getId()))
                .findFirst();

        if (oferta.isPresent()) {
            return producto.getPrecio() * oferta.get().getDescuento() / 100;
        }
        return producto.getPrecio(); // No hay descuento, devuelve el precio original.
    }
}