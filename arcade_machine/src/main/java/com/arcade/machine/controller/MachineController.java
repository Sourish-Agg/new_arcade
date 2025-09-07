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

    // POST new machine
    @PostMapping
    public String addMachine(@RequestBody MachineModel machine) {
        return machineService.addMachine(machine);
    }
}

