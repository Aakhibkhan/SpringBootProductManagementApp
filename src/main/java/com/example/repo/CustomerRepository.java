package com.example.repo;

import com.example.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * Repository interface for Customer entity.
 * Extends JpaRepository to provide CRUD and pagination capabilities.
 * Includes custom query methods to find customers by username and email.
 */
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    /**
     * Retrieves a Customer by their unique username.
     * Useful for authentication and user lookups.
     *
     * @param username the username to search for
     * @return Optional containing Customer if found, otherwise empty
     */
    Optional<Customer> findByUsername(String username);

    /**
     * Retrieves a Customer by their unique email address.
     * Useful for validating email uniqueness during registration.
     *
     * @param email the email to search for
     * @return Optional containing Customer if found, otherwise empty
     */
    Optional<Customer> findByEmail(String email);
}
