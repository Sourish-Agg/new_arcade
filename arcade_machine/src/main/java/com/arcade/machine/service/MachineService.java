package com.arcade.machine.service;

import com.arcade.machine.model.MachineModel;
import com.arcade.machine.repository.MachineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MachineService {

    @Autowired
    private MachineRepository machineRepository;

    public List<MachineModel> getAllMachines() {
        return machineRepository.findAll();
    }

    public String addMachine(MachineModel machine) {
        int rows = machineRepository.save(machine);
        return rows > 0 ? "Machine added successfully!" : "Failed to add machine.";
    }
}
