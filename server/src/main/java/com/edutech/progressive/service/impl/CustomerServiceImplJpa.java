package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.List;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Customers;
import com.edutech.progressive.exception.CustomerAlreadyExistsException;
import com.edutech.progressive.repository.CustomerRepository;
import com.edutech.progressive.repository.AccountRepository;
import com.edutech.progressive.repository.TransactionRepository;
import com.edutech.progressive.service.CustomerService;

@Service
public class CustomerServiceImplJpa implements CustomerService {

    private final CustomerRepository customerRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    public CustomerServiceImplJpa(
            CustomerRepository customerRepository) {

        this.customerRepository = customerRepository;
    }

    @Override
    public List<Customers> getAllCustomers() throws SQLException {
        return customerRepository.findAll();
    }

    @Override
    public Customers getCustomerById(int customerId)
            throws SQLException {

        return customerRepository.findById(customerId)
                .orElse(null);
    }

    @Override
    public int addCustomer(Customers customers)
            throws SQLException {

        Customers existingCustomer =
                customerRepository.findByEmail(
                        customers.getEmail());

        if (existingCustomer != null) {
            throw new CustomerAlreadyExistsException(
                    "Customer already exists with email: "
                            + customers.getEmail());
        }

        Customers savedCustomer =
                customerRepository.save(customers);

        return savedCustomer.getCustomerId();
    }

    @Override
    public void updateCustomer(Customers customers)
            throws SQLException {

        Customers existingCustomer =
                customerRepository.findByEmail(
                        customers.getEmail());

        if (existingCustomer != null
                && existingCustomer.getCustomerId()
                != customers.getCustomerId()) {

            throw new CustomerAlreadyExistsException(
                    "Customer already exists with email: "
                            + customers.getEmail());
        }

        customerRepository.save(customers);
    }

    @Override
    @Transactional
    public void deleteCustomer(int customerId)
            throws SQLException {

        transactionRepository.deleteByCustomerId(customerId);

        accountRepository.deleteByCustomerCustomerId(customerId);

        customerRepository.deleteById(customerId);
    }

    @Override
    public List<Customers> getAllCustomersSortedByName()
            throws SQLException {

        return customerRepository.findAll(
                Sort.by(Sort.Direction.ASC, "name"));
    }
}