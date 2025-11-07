package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Employee> getEmployees() {
        String sql = "SELECT * FROM EMPLOYEE";
        List<Employee> employees = jdbcTemplate.query(
                sql,
                new EmployeeRowMapper()
        );
        return employees;
    }
    public Employee getEmployee(int id) {
        String sql = "SELECT * FROM EMPLOYEE WHERE ID = ?";
        Employee employee = jdbcTemplate.queryForObject(
                sql,
                new Object[]{id},
                new EmployeeRowMapper()
        );
        return employee;
    }




    public int updateEmployeeEmail(int id, String newEmail) {
        String sql = "UPDATE EMPLOYEE SET email= ? where ID= ?";
        return jdbcTemplate.update(
                sql,
                new Object[]{newEmail, id}
        );

    }


    public int deleteEmployee(int id) {
        String sql = "DELETE FROM EMPLOYEE WHERE ID= ?";
        return jdbcTemplate.update(
                sql,
                new Object[]{id}
        );

    }
    public int addEmployee(Employee employee) {
        String sql = "INSERT INTO EMPLOYEE (first_name, last_name, email) VALUES (?, ?, ?)";
        return jdbcTemplate.update( // we do update here NOT DELETE
                sql,
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail()
        );
    }
}