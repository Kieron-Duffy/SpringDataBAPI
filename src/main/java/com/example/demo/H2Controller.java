package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
public class H2Controller {

    @Autowired
    private EmployeeDAO employeeDAO;

    @Autowired
    private CustomerDAO customerDAO;

    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    @RequestMapping("/firstnames")
    public String returnFirstNames() {
        List<String> names = jdbcTemplate.
                queryForList("SELECT first_name from employee", String.class);

        String output = "";
        for (String name : names) {
            output += name;
        }

        return output;
    }

    @RequestMapping("/firstnamesCustomer")
    public String returnFirstNamesCustomer() {
        List<String> names = jdbcTemplate.
                queryForList("SELECT first_name from CUSTOMER", String.class);

        String output = "";
        for (String name : names) {
            output += name;
        }

        return output;
    }


    public H2Controller(EmployeeDAO employeeDAO) {
        this.employeeDAO = employeeDAO;

    }


    @RequestMapping("/employee/{id}")
    public Employee getEmployee(@PathVariable int id) {
        return employeeDAO.getEmployee(id);
    }

    @RequestMapping("/customer/{id}")
    public Customer getCustomer(@PathVariable int id) {
        return customerDAO.getCustomer(id); // <-- Use the injected bean
    }





    @RequestMapping("/employee/updateEmail/{id}")
    public String updateEmployeeEmail(@PathVariable int id, @RequestParam String email) {

        // if it's 0 - no rows got updated
        // if it's 1 - one row got updated
        // if it's X - X rows got updated
        int updatedRows =  employeeDAO.updateEmployeeEmail(id, email);

        if (updatedRows > 0) {
            return "Email updated successfully";
        } else {
            return "Employee not found";
        }

    }

    @RequestMapping("/employee/delete/{id}")
    public String deleteEmployee(@PathVariable int id) {

        // if it's 0 - no rows got updated
        // if it's 1 - one row got updated
        // if it's X - X rows got updated
        int deletedRows =  employeeDAO.deleteEmployee(id);

        if (deletedRows > 0) {
            return "Employee deleted successfully";
        } else {
            return "Employee not found";
        }

    }

    @RequestMapping("/customer/delete/{id}")
    public String deleteCustomer(@PathVariable int id) {

        // if it's 0 - no rows got updated
        // if it's 1 - one row got updated
        // if it's X - X rows got updated
        int deletedRows =  customerDAO.deleteCustomer(id);

        if (deletedRows > 0) {
            return "Customer deleted successfully";
        } else {
            return "Customer not found";
        }

    }

    @PostMapping("/employee/add")
    public String addEmployee(@RequestBody Employee employee) {

        int insertedRows =  employeeDAO.addEmployee(employee);

        if (insertedRows > 0) {
            return "Employee inserted successfully";
        } else {
            return "Failed to insert Employee";
        }
    }

}





