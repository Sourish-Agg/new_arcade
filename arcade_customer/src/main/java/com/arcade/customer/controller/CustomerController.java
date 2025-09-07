package com.arcade.customer.controller;

import com.arcade.customer.model.CustomerModel;
import com.arcade.customer.repository.CustomerRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    private final CustomerRepository customerRepository;

    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // GET all customers
    @GetMapping
    public List<CustomerModel> getAllCustomers() {
        return customerRepository.findAll();
    }

    // POST new customer
    @PostMapping
    public String addCustomer(@RequestBody CustomerModel customer) {
        customerRepository.save(customer);
        return "Customer saved successfully!";
    }
}

