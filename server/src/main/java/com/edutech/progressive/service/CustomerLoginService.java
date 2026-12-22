package com.edutech.progressive.service;

import com.edutech.progressive.entity.Customers;
import com.edutech.progressive.entity.Accounts;
import com.edutech.progressive.entity.Transactions;
import com.edutech.progressive.exception.CustomerAlreadyExistsException;
import com.edutech.progressive.repository.CustomerRepository;
import com.edutech.progressive.repository.AccountRepository;
import com.edutech.progressive.repository.TransactionRepository;
import com.edutech.progressive.service.impl.CustomerServiceImplJpa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerLoginService implements UserDetailsService {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    private CustomerServiceImplJpa customerServiceJpa;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    public CustomerLoginService(
            CustomerRepository customerRepository,
            PasswordEncoder passwordEncoder) {

        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Customers> getAllUsers() {

        return customerRepository.findAll();
    }

    public Optional<Customers> getUserById(Integer userId) {

        return customerRepository.findById(userId);
    }

    public Customers getUserByName(String username) {

        return customerRepository.findByUsername(username);
    }

    public Customers createUser(Customers user) {

        if (user.getUsername() == null
                || user.getUsername().isBlank()
                || user.getPassword() == null
                || user.getPassword().isBlank()
                || user.getEmail() == null
                || user.getEmail().isBlank()) {

            throw new IllegalArgumentException(
                    "Username, email and password are required");
        }

        if (customerRepository.findByUsername(
                user.getUsername()) != null) {

            throw new CustomerAlreadyExistsException(
                    "Username already exists");
        }

        if (customerRepository.findByEmail(
                user.getEmail()) != null) {

            throw new CustomerAlreadyExistsException(
                    "Email already exists");
        }

        user.setCustomerId(0);
        user.setRole("USER");

        user.setPassword(
                passwordEncoder.encode(user.getPassword()));

        return customerRepository.save(user);
    }

    public Customers updateUser(Customers user) {

        try {

            customerServiceJpa.updateCustomer(user);

            return customerRepository.findById(
                    user.getCustomerId()).orElse(null);

        } catch (SQLException e) {

            throw new IllegalStateException(
                    "Unable to update customer", e);
        }
    }

    public void deleteUser(Integer id) {

        try {
            customerServiceJpa.deleteCustomer(id);

        } catch (SQLException e) {

            throw new IllegalStateException(
                    "Unable to delete customer", e);
        }
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        Customers user =
                customerRepository.findByUsername(username);

        if (user == null) {

            throw new UsernameNotFoundException(
                    "User not found");
        }

        if (!"USER".equals(user.getRole())
                && !"ADMIN".equals(user.getRole())) {

            throw new UsernameNotFoundException(
                    "Invalid user role");
        }

        if (user.getPassword() == null) {

            throw new UsernameNotFoundException(
                    "Password not configured");
        }

        return User.withUsername(user.getUsername())
                .password(user.getPassword())
                .authorities(user.getRole())
                .build();
    }

    // Retain the methods from the original GitHub skeleton

    public List<Customers> getAllCustomers() {
        return getAllUsers();
    }

    public Optional<Customers> getCustomerById(Integer id) {
        return getUserById(id);
    }

    public Customers getCustomerByName(String username) {
        return getUserByName(username);
    }

    public Customers createCustomer(Customers customer) {
        return createUser(customer);
    }

    public Customers updateCustomer(Customers customer) {
        return updateUser(customer);
    }

    // Ownership checks for secured endpoints

    public boolean ownsCustomer(String username, int customerId) {

        Customers customer =
                customerRepository.findById(customerId)
                        .orElse(null);

        return customer != null
                && username.equals(customer.getUsername());
    }

    public boolean ownsCustomer(String username, String customerId) {

        try {
            return ownsCustomer(
                    username, Integer.parseInt(customerId));

        } catch (NumberFormatException e) {
            return false;
        }
    }

    public boolean ownsAccount(String username, int accountId) {

        Accounts account =
                accountRepository.findById(accountId)
                        .orElse(null);

        return account != null
                && account.getCustomer() != null
                && username.equals(
                        account.getCustomer().getUsername());
    }

    public boolean ownsTransaction(
            String username, int transactionId) {

        Transactions transaction =
                transactionRepository.findById(transactionId)
                        .orElse(null);

        return transaction != null
                && transaction.getAccount() != null
                && ownsAccount(
                        username, transaction.getAccountId());
    }
}