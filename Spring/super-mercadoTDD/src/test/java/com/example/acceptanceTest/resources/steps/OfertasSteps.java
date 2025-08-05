package com.example.acceptanceTest.resources.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OfertasSteps {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String SPRINGBOOT_URL = "http://localhost:8082/api";
    private double totalCalculado;

    @Given("un cliente agrega los siguientes productos al carrito")
    public void unClienteAgregaLosSiguientesProductosAlCarrito(DataTable dataTable) {
        List<Map<String, String>> productosAsMap = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> producto : productosAsMap) {
            restTemplate.postForEntity(SPRINGBOOT_URL+"/carrito/agregar", producto, String.class);
            System.out.println("llegamos aqui");
        }
    }

    @When("calcula el precio total")
    public void calculaElPrecioTotal() {
        ResponseEntity<Double> response = restTemplate.getForEntity(SPRINGBOOT_URL + "/carrito/total", Double.class);
        totalCalculado = response.getBody();
    }

    @Then("el precio total es {string}")
    public void elPrecioTotalEs(String precioEsperado) {
        assertTrue(Double.parseDouble(precioEsperado) == totalCalculado, "El precio "+precioEsperado+" no coincide con el calculado "+totalCalculado);
    }
}