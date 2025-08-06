package com.example.repo;

import com.example.entity.Product;
import com.example.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repository interface for Product entity.
 * Provides CRUD operations and custom query methods related to products.
 */
public interface ProductRepository extends JpaRepository<Product, Integer> {

    /**
     * Retrieves all products associated with the specified Customer.
     * This method helps in fetching products belonging to a particular user.
     *
     * @param customer the owning Customer entity
     * @return list of products owned by the given customer
     */
    List<Product> findByCustomer(Customer customer);
}
