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

    public MachineModel getMachineById(int id) {
        return machineRepository.findById(id);
    }

    public String addMachine(MachineModel machine) {
        int rows = machineRepository.save(machine);
        return rows > 0 ? "Machine added successfully!" : "Failed to add machine.";
    }

    public MachineModel updateMachine(int id, MachineModel machine) {
        int rows = machineRepository.update(id, machine);
        return rows > 0 ? machineRepository.findById(id) : null;
    }

    public void deleteMachineById(int id) {
        machineRepository.deleteById(id);
    }
}
