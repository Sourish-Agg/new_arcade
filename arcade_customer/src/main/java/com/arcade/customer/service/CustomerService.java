package com.arcade.customer.service;

import com.arcade.customer.model.CustomerModel;
import com.arcade.customer.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository repository;

    public List<CustomerModel> getAllCustomers() {
        return repository.findAll();
    }

    public void addCustomer(CustomerModel customer) {
        repository.save(customer);
    }
}
