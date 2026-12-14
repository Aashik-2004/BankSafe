package com.edutech.progressive.dao;
import com.edutech.progressive.entity.Customers;
import com.edutech.progressive.dto.CustomerAccountInfo;
import com.edutech.progressive.entity.Customers; //assuming a class for combined info exists or using obj
import java.util.List;
import java.sql.SQLException;
import java.util.ArrayList;

public class CustomerDAOImpl implements CustomerDAO{
    @Override
    public List<Customers> getAllCustomers() throws SQLException {
        // TODO Auto-generated method stub
        return new ArrayList<>();
    }
    @Override
    public Customers getCustomerById(int customerId) throws SQLException {
        // TODO Auto-generated method stub
        return null;
    }
   @Override
   public int addCustomer(Customers customers) throws SQLException {
       // TODO Auto-generated method stub
       return -1;
   }
   @Override
   public void updateCustomer(Customers customers) throws SQLException {
       // TODO Auto-generated method stub
       
   }
   @Override
   public void deleteCustomer(int customerId) throws SQLException {
       // TODO Auto-generated method stub
       
   }
   @Override
   public CustomerAccountInfo getCustomerAccountInfo(int customerId) throws SQLException {
       // TODO Auto-generated method stub
       return null;
   }

    }


