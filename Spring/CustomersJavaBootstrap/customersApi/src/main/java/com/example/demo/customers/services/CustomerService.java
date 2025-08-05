package com.example.demo.customers.services;

import com.example.demo.customers.entities.Customer;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService implements ICustomerService {

    private List<Customer> customers = new ArrayList<>();

    public CustomerService() {
        Customer c = new Customer(1, "pepe", "gerardo", "email@gmail.com", "address");
        Customer c2 = new Customer(2, "pepe2", "gerardo2", "email2@gmail.com", "address2");
        this.customers.add(c);
        this.customers.add(c2);
    }


    public Customer getCustomer(Integer id) {
        for (Customer c : this.customers) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }


    public List<Customer> getAllCustomers() {
        return this.customers;
    }


    public void addCustomer(Customer customer) {
        //Preguntar si no viene con id, si es el caso agarrar el max id y subirle +1
        if(customer.getId() == null){
            customer.setId(this.customers.size() + 1);
        }
        this.customers.add(customer);
    }


    public void removeCustomer(Integer id) {
        for (Customer c : this.customers) {
            if (c.getId() == id) {
                this.customers.remove(c);
                break;
            }
        }
        return;
    }

    public void updateCustomer(Integer id, Customer customer) {
        Customer c = this.customers.get(id);
        c.setFirstName(customer.getFirstName());
        c.setLastName(customer.getLastName());
        c.setEmail(customer.getEmail());
        c.setAddress(customer.getAddress());
        this.customers.set(id, c);
        return;
    }


    public List<Customer> searchCustomer(String firstName, String lastName) {
        List<Customer> result = new ArrayList<>();
        for (Customer c : this.customers) {
            if (firstName != null && firstName.equals(c.getFirstName())) {
                result.add(c);
                continue;
            }
            if (lastName != null && lastName.equals(c.getLastName())) {
                result.add(c);
            }
        }
        return result;
    }
}