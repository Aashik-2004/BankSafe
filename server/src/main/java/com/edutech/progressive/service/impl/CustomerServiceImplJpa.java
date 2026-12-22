package com.edutech.progressive.service.impl;
import java.sql.SQLException;
import java.util.List;
import javax.transaction.Transactional;
import com.edutech.progressive.entity.Customers;
import com.edutech.progressive.exception.CustomerAlreadyExistsException;
import com.edutech.progressive.repository.CustomerRepository;
import com.edutech.progressive.repository.AccountRepository;
import com.edutech.progressive.repository.TransactionRepository;
import com.edutech.progressive.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@Service
public class CustomerServiceImplJpa implements CustomerService {
        
    @Autowired
    PasswordEncoder passwordEncoder;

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

        validateRole(customers);
        validateUnique(customers, 0);

        if (customers.getPassword() == null
                || customers.getPassword().isBlank()) {

            throw new IllegalArgumentException(
                    "Password cannot be empty");
        }

        customers.setCustomerId(0);

        customers.setPassword(
                passwordEncoder.encode(customers.getPassword()));

        Customers savedCustomer =
                customerRepository.save(customers);

        return savedCustomer.getCustomerId();
    }

    @Override
    @Transactional
    public void updateCustomer(Customers customers)
            throws SQLException {

        Customers existingCustomer =
                customerRepository.findById(
                        customers.getCustomerId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Customer not found"));

        Authentication authentication =
                SecurityContextHolder.getContext()
                        .getAuthentication();

        if (authentication != null) {

            boolean isAdmin = authentication.getAuthorities()
                    .stream()
                    .anyMatch(a ->
                            "ADMIN".equals(a.getAuthority()));

            boolean isUser = authentication.getAuthorities()
                    .stream()
                    .anyMatch(a ->
                            "USER".equals(a.getAuthority()));

            if (isUser && !isAdmin) {

                if (!authentication.getName().equals(
                        existingCustomer.getUsername())) {

                    throw new AccessDeniedException(
                            "You can update only your own details");
                }

                customers.setRole(existingCustomer.getRole());
            }
        }

        if (customers.getName() == null) {
            customers.setName(existingCustomer.getName());
        }

        if (customers.getEmail() == null) {
            customers.setEmail(existingCustomer.getEmail());
        }

        if (customers.getUsername() == null) {
            customers.setUsername(existingCustomer.getUsername());
        }

        validateRole(customers);

        validateUnique(customers, customers.getCustomerId());

        String newPassword = customers.getPassword();

        String oldPassword = existingCustomer.getPassword();

        if (newPassword == null || newPassword.isBlank()) {

            customers.setPassword(oldPassword);

        } else if (oldPassword != null
                && passwordEncoder.matches(
                        newPassword, oldPassword)) {

            customers.setPassword(oldPassword);

        } else {

            customers.setPassword(
                    passwordEncoder.encode(newPassword));
        }

        customerRepository.save(customers);
    }

    @Override
    @Transactional
    public void deleteCustomer(int customerId)
            throws SQLException {

        if (!customerRepository.existsById(customerId)) {
            return;
        }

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

        if (!"USER".equals(role) && !"ADMIN".equals(role)) {

            throw new IllegalArgumentException(
                    "Role must be USER or ADMIN");
        }
    }

    private void validateUnique(
            Customers customers, int currentId) {

        if (customers.getEmail() == null
                || customers.getEmail().isBlank()
                || customers.getUsername() == null
                || customers.getUsername().isBlank()) {

            throw new IllegalArgumentException(
                    "Email and username are required");
        }

        Customers existingEmail =
                customerRepository.findByEmail(
                        customers.getEmail());

        if (existingEmail != null
                && existingEmail.getCustomerId() != currentId) {

            throw new CustomerAlreadyExistsException(
                    "Email already exists");
        }

        Customers existingUsername =
                customerRepository.findByUsername(
                        customers.getUsername());

        if (existingUsername != null
                && existingUsername.getCustomerId() != currentId) {

            throw new CustomerAlreadyExistsException(
                    "Username already exists");
        }
    }
}