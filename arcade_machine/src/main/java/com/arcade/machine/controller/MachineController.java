package com.arcade.machine.controller;

import com.arcade.machine.model.MachineModel;
import com.arcade.machine.service.MachineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/machines")
public class MachineController {

    @Autowired
    private MachineService machineService;

    // GET all machines
    @GetMapping
    public List<MachineModel> getMachines() {
        return machineService.getAllMachines();
    }

    // GET machine by id
    @GetMapping("/{id}")
    public MachineModel getMachineById(@PathVariable int id) {
        return machineService.getMachineById(id);
    }

    // POST new machine
    @PostMapping
    public String addMachine(@RequestBody MachineModel machine) {
        return machineService.addMachine(machine);
    }

    // UPDATE machine
    @PutMapping("/{id}")
    public MachineModel updateMachine(@PathVariable int id, @RequestBody MachineModel machine) {
        return machineService.updateMachine(id, machine);
    }

    // DELETE machine
    @DeleteMapping("/{id}")
    public void deleteMachine(@PathVariable int id) {
        machineService.deleteMachineById(id);
    }

    // health check
    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }
}

