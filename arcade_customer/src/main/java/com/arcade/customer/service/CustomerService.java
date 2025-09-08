package com.arcade.customer.service;

import com.arcade.customer.dto.MachineDto;
import com.arcade.customer.model.CustomerModel;
import com.arcade.customer.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Arrays;
import java.util.List;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository repository;

    private final RestClient machineClient;

    @Autowired
    public CustomerService(RestClient.Builder builder,
                           @Value("${machine.service.base-url:http://localhost:9001/machines}") String machineBaseUrl) {
        this.machineClient = builder.baseUrl(machineBaseUrl).build();
    }

    public List<CustomerModel> getAllCustomers() {
        return repository.findAll();
    }

    public void addCustomer(CustomerModel customer) {
        repository.save(customer);
    }

    // Cross-service calls to arcade_machine
    public List<MachineDto> getAllMachinesFromMachineService() {
        MachineDto[] arr = machineClient.get()
                .retrieve()
                .body(MachineDto[].class);
        return arr == null ? List.of() : Arrays.asList(arr);
    }

    public String addMachineViaMachineService(MachineDto dto) {
        return machineClient.post()
                .body(dto)
                .retrieve()
                .body(String.class);
    }

    public MachineDto updateMachineViaMachineService(int id, MachineDto dto) {
        return machineClient.put()
                .uri("/{id}", id)
                .body(dto)
                .retrieve()
                .body(MachineDto.class);
    }

    public void deleteMachineViaMachineService(int id) {
        machineClient.delete()
                .uri("/{id}", id)
                .retrieve();
    }
}
