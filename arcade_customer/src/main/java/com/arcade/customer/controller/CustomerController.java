package com.arcade.customer.controller;

import com.arcade.customer.dto.MachineDto;
import com.arcade.customer.model.CustomerModel;
import com.arcade.customer.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // GET all customers
    @GetMapping
    public List<CustomerModel> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    // POST new customer
    @PostMapping
    public String addCustomer(@RequestBody CustomerModel customer) {
        customerService.addCustomer(customer);
        return "Customer saved successfully!";
    }

    // Cross-service: list machines
    @GetMapping("/machines")
    public List<MachineDto> getAllMachinesFromMachineService() {
        return customerService.getAllMachinesFromMachineService();
    }

    // Cross-service: create machine
    @PostMapping("/machines")
    public String createMachineViaMachineService(@RequestBody MachineDto dto) {
        return customerService.addMachineViaMachineService(dto);
    }

    // Cross-service: update machine
    @PutMapping("/machines/{id}")
    public MachineDto updateMachineViaMachineService(@PathVariable int id, @RequestBody MachineDto dto) {
        return customerService.updateMachineViaMachineService(id, dto);
    }

    // Cross-service: delete machine
    @DeleteMapping("/machines/{id}")
    public void deleteMachineViaMachineService(@PathVariable int id) {
        customerService.deleteMachineViaMachineService(id);
    }

    // health check
    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }
}

