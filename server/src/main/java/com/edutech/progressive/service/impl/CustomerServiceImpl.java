package com.edutech.progressive.service.impl;

import com.edutech.progressive.dao.CustomerDAO;
import com.edutech.progressive.dao.CustomerDAOImpl;
import com.edutech.progressive.entity.Customers;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerServiceImpl {
    private CustomerDAO customerDAO; // data access obj for customer operations
    //Constructor to initialize the customer dao
    public CustomerServiceImpl(CustomerDAO customerDAO){
        this.customerDAO =  customerDAO;
    }
    public List<Customers> getAllCustomers() throws SQLException{
        //returns a list of all customers (currently returns empty list.)
        return customerDAO.getAllCustomers();
    }
    public int addCustomer(Customers customers)throws SQLException{
        //adds a customer and returns the generated id (currently -1)
        return customerDAO.addCustomer(customers);
    }
    
    public void updateCustomer(Customers customers)throws SQLException{
        //updates. currently nothing
        customerDAO.updateCustomer(customers);
    }
    public void deleteCustomer(int customerId)throws SQLException{
        //deletes currently nothing
        customerDAO.deleteCustomer(customerId);
    }
    public Customers getCustomerById(int customerId)throws SQLException{
        //returns null rn but returns cuatomer by id
        return customerDAO.getCustomerById(customerId);
    }
public List <Customers> getAllCustomersSortedByName() throws SQLException{
    List <Customers> customers = customerDAO.getAllCustomers();

    java.util.Collections.sort(customers);
    return customers;
}
}

