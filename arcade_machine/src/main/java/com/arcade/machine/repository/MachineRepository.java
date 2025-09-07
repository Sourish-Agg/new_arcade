package com.arcade.machine.repository;

import com.arcade.machine.model.MachineModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class MachineRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private MachineModel mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new MachineModel(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("status")
        );
    }

    // Get all machines
    public List<MachineModel> findAll() {
        String sql = "SELECT * FROM machines";
        return jdbcTemplate.query(sql, this::mapRow);
    }

    // Insert new machine
    public int save(MachineModel machine) {
        String sql = "INSERT INTO machines (name, status) VALUES (?, ?)";
        return jdbcTemplate.update(sql, machine.getName(), machine.getStatus());
    }
}
