package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CustomerDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Customer> getCustomer() {
        String sql = "SELECT * FROM CUSTOMER";
        List<Customer> customers = jdbcTemplate.query(
                sql,
                new CustomerRowMapper()
        );
        return customers;
    }
    public Customer getCustomer(int id) {
        String sql = "SELECT * FROM CUSTOMER WHERE ID = ?";
        Customer customer = jdbcTemplate.queryForObject(
                sql,
                new Object[]{id},
                new CustomerRowMapper()
        );
        return customer;
    }

    public int deleteCustomer(int id) {
        String sql = "DELETE FROM CUSTOMER WHERE ID= ?";
        return jdbcTemplate.update(
                sql,
                new Object[]{id}
        );

    }


}