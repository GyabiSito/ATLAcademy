package com.example.demo.customers.services;

import com.example.demo.customers.entities.Customer;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin(origins="*")
public interface ICustomerService {


    Customer getCustomer(Integer id);
    List<Customer> getAllCustomers();
    void addCustomer(Customer customer);
    void removeCustomer(Integer id);
    void updateCustomer(Integer id, Customer customer);
    List<Customer> searchCustomer(String firstName, String lastName);
}
