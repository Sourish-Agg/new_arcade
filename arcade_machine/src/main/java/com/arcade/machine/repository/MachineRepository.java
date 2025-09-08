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
        String sql = "SELECT id, name, status FROM machines";
        return jdbcTemplate.query(sql, this::mapRow);
    }

    // Get machine by id
    public MachineModel findById(int id) {
        String sql = "SELECT id, name, status FROM machines WHERE id = ?";
        List<MachineModel> rows = jdbcTemplate.query(sql, this::mapRow, id);
        return rows.isEmpty() ? null : rows.get(0);
    }

    // Insert new machine
    public int save(MachineModel machine) {
        String sql = "INSERT INTO machines (name, status) VALUES (?, ?)";
        return jdbcTemplate.update(sql, machine.getName(), machine.getStatus());
    }

    // Update machine
    public int update(int id, MachineModel machine) {
        String sql = "UPDATE machines SET name = ?, status = ? WHERE id = ?";
        return jdbcTemplate.update(sql, machine.getName(), machine.getStatus(), id);
    }

    // Delete machine
    public int deleteById(int id) {
        String sql = "DELETE FROM machines WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
}
