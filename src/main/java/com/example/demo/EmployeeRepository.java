package com.example.demo;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeRepository {

    private final JdbcTemplate jdbcTemplate;

    public EmployeeRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Maps a SQL ResultSet row to an Employee object
    private final RowMapper<Employee> rowMapper = (rs, rowNum) -> new Employee(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("department"),
            rs.getDouble("salary")
    );

    // CREATE
    public int save(Employee employee) {
        String sql = "INSERT INTO employees (name, department, salary) VALUES (?, ?, ?)";
        return jdbcTemplate.update(sql, employee.getName(), employee.getDepartment(), employee.getSalary());
    }

    // READ ALL
    public List<Employee> findAll() {
        String sql = "SELECT id, name, department, salary FROM employees";
        return jdbcTemplate.query(sql, rowMapper);
    }

    // READ BY ID
    public Employee findById(int id) {
        String sql = "SELECT id, name, department, salary FROM employees WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, rowMapper, id);
    }

    // UPDATE
    public int updateSalary(int id, double newSalary) {
        String sql = "UPDATE employees SET salary = ? WHERE id = ?";
        return jdbcTemplate.update(sql, newSalary, id);
    }

    // DELETE
    public int deleteById(int id) {
        String sql = "DELETE FROM employees WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
}
