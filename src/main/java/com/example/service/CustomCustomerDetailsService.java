package com.example.service;

import com.example.entity.Customer;
import com.example.entity.Product;
import com.example.repo.CustomerRepository;
import com.example.repo.ProductRepository;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

/**
 * Custom implementation of Spring Security's UserDetailsService.
 * Responsible for loading user-specific data during authentication.
 * Transforms Customer entities into Spring Security UserDetails.
 */
@Service
public class CustomCustomerDetailsService implements UserDetailsService {

    private final CustomerRepository customerRepository;

    @Autowired
    private ProductRepository productRepository;

    /**
     * Constructor-based injection for CustomerRepository.
     *
     * @param customerRepository Repository for accessing customer data.
     */
    public CustomCustomerDetailsService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    /**
     * Loads user details by username for Spring Security authentication.
     * Throws UsernameNotFoundException if user does not exist.
     * 
     * @param username the username identifying the user whose data is required.
     * @return UserDetails object containing username, password, and granted authorities.
     * @throws UsernameNotFoundException if no matching user found.
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Customer customer = customerRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));

        // Default to ROLE_USER if role is null or blank
        String role = (customer.getRole() == null || customer.getRole().isBlank())
                ? "ROLE_USER" : customer.getRole();

        // Ensure role string starts with "ROLE_" prefix
        if (!role.startsWith("ROLE_")) {
            role = "ROLE_" + role;
        }

        GrantedAuthority authority = new SimpleGrantedAuthority(role);

        // Return Spring Security User with username, password and authorities
        return new User(customer.getUsername(), customer.getPassword(), Collections.singletonList(authority));
    }

    /**
     * Persists a new or existing Customer entity to the database.
     * Typically used during registration or profile updates.
     * 
     * @param customer Customer entity to save
     */
    public void save(@Valid Customer customer) {
        customerRepository.save(customer);
    }

    /**
     * Persists a new or existing Product entity to the database.
     *
     * @param product Product entity to save
     */
    public void save(Product product) {
        productRepository.save(product);
    }
}
