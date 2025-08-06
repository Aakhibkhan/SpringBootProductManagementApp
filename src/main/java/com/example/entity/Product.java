package com.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

/**
 * Entity class representing a Product owned by a Customer.
 * Maps to the "products" table in the database.
 * Uses JPA for ORM and Jakarta Bean Validation for field constraints.
 */
@Entity
@Table(name = "products")
@Data
public class Product {

    /**
     * Primary key for the Product entity.
     * Auto-generated using identity strategy for uniqueness.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * Name of the product.
     * Required field with length between 3 and 50 characters.
     */
    @NotBlank(message = "Name is mandatory")
    @Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
    private String name;

    /**
     * Price of the product.
     * Must be provided and greater than zero.
     */
    @NotNull(message = "Price is mandatory")
    @Positive(message = "Price must be positive")
    private Double price;

    /**
     * Quantity of the product available.
     * Must be provided and greater than zero.
     */
    @NotNull(message = "Quantity is mandatory")
    @Positive(message = "Quantity must be positive")
    private Integer qty;

    /**
     * The owning Customer entity.
     * Many products can belong to one customer.
     * Fetch type set to LAZY to optimize performance by loading on demand.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;
}
