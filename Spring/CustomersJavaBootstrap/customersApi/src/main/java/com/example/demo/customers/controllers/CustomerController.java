package com.example.demo.customers.controllers;

import com.example.demo.customers.entities.Customer;
import com.example.demo.customers.services.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins="*")
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    public CustomerController() {

    }

    @CrossOrigin(origins="*")
    @GetMapping("/customer/{id}")
    public Customer getCustomer(@PathVariable Integer id) {
        return this.customerService.getCustomer(id);
    }

    @GetMapping("/customers")
    public List<Customer> getAllCustomers() {
        return this.customerService.getAllCustomers();
    }

    @PostMapping("/customer")
    public void addCustomer(@RequestBody  Customer customer) {
        this.customerService.addCustomer(customer);
    }

    @DeleteMapping("/customer/{id}")
    public void removeCustomer(@PathVariable Integer id) {
        this.customerService.removeCustomer(id);
    }
    @PutMapping("/customer/{id}")
    public void updateCustomer(@PathVariable Integer id, @RequestBody  Customer customer) {
        this.customerService.updateCustomer(id, customer);
    }

    @GetMapping("/customers/search")
    public List<Customer> searchCustomer(@RequestParam(name="firstname",required = false) String firstName,
                                         @RequestParam(name="lastname",required = false) String lastName) {
        return this.customerService.searchCustomer(firstName, lastName);
    }
//
//    @GetMapping("/prueba2")
//    public List<String> prueba2() {
//        List<String> lista = new ArrayList<>();
//        lista.add("Holamundo");
//        lista.add("Holamundo2");
//        return lista;
//
//    }
//
//    @GetMapping("/prueba3")
//    public Map<String, String> prueba3() {
//        Map<String, String> mapa = new HashMap<>();
//        mapa.put("Holamundo", "Holamundo");
//        mapa.put("Holamundo2", "Holamundo2");
//        return mapa;
//    }
//
//    @GetMapping("/prueba4")
//    public List<Customer> prueba4() {
//        List<Customer> lista = new ArrayList<>();
//        Customer c = new Customer("pepe","gerardo","email@gmail.com","address");
//        Customer c2 = new Customer("pepe2","gerardo2","email2@gmail.com","address2");
//        lista.add(c);
//        lista.add(c2);
//        return lista;
//    }

}
