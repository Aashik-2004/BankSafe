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
 
    @Autowired
    TransactionRepository transactionRepository;
 
    @Autowired
    AccountRepository accountRepository;
 
    private final CustomerRepository customerRepository;
 
    @Autowired
    public CustomerServiceImplJpa(
            CustomerRepository customerRepository) {
 
        this.customerRepository = customerRepository;
    }
 
    @Override
    public List<Customers> getAllCustomers()
            throws SQLException {
 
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
 
        validateRole(customers);
 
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
 
        validateRole(customers);
 
        customerRepository.save(customers);
    }
 
    @Override
    @Transactional
    public void deleteCustomer(int customerId)
            throws SQLException {
 
        Customers customer =
                customerRepository.findById(customerId)
                        .orElse(null);
 
        if (customer == null) {
            return;
        }
 
        validateRole(customer);
 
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
 
    private void validateRole(Customers customers) {
 
        String role = customers.getRole();
 
        if (role == null || role.trim().isEmpty()) {
 
            throw new IllegalArgumentException(
                    "Role cannot be null or empty");
        }
 
        if (!"USER".equals(role)
                && !"ADMIN".equals(role)) {
 
            throw new IllegalArgumentException(
                    "Role must be USER or ADMIN");
        }
    }
}