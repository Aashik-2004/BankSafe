package com.edutech.progressive.service.impl;

import com.edutech.progressive.entity.Customers;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

@Service 
public class CustomerServiceImplArraylist {
    private static List<Customers> customersList = new ArrayList<>();

    public List<Customers> getAllCustomers() throws SQLException {
        return customersList;
    }

    public int addCustomer(Customers customers) throws SQLException {
        customersList.add(customers);
        return customersList.size();
    }

    public List<Customers> getAllCustomersSortedByName() throws SQLException {
        List<Customers> sortedList = new ArrayList<>(customersList);
        Collections.sort(sortedList);
        return sortedList;
    }

    public void emptyArrayList() {
        customersList = new ArrayList<>();
    }

}