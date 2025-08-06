package com.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * Entity class representing a Customer in the application.
 * Maps to the "customers" table in the database.
 * Utilizes JPA annotations for ORM and Jakarta Bean Validation
 * for input validation constraints.
 */
@Entity
@Table(name = "customers")
@Data
public class Customer {

    /**
     * Primary key for the Customer entity.
     * Auto-generated identity strategy for unique IDs.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Unique username for customer login.
     * Cannot be blank and must be unique across records.
     */
    @NotBlank(message = "Username is mandatory")
    @Column(unique = true, nullable = false)
    private String username;

    /**
     * Unique email address of the customer.
     * Validated for proper email format and cannot be blank.
     */
    @NotBlank(message = "Email is mandatory")
    @Email(message = "Invalid email format")
    @Column(unique = true, nullable = false)
    private String email;

    /**
     * Encrypted password used for authentication.
     * Cannot be blank and stored securely (hashed externally).
     */
    @NotBlank(message = "Password is mandatory")
    @Column(nullable = false)
    private String password;

    /**
     * Role assigned to the customer.
     * Used for authorization (e.g., ROLE_USER, ROLE_ADMIN).
     */
    @Column(nullable = false)
    private String role;
}
