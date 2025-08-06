package com.example.controller;

import com.example.entity.Product;
import com.example.entity.Customer;
import com.example.repo.ProductRepository;
import com.example.repo.CustomerRepository;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controller responsible for managing CRUD operations for products.
 * All product actions are scoped to the currently authenticated customer,
 * ensuring data isolation and security.
 */
@Controller
public class ProductController {

    private static final Logger logger = LoggerFactory.getLogger(ProductController.class);

    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;

    /**
     * Constructor-based dependency injection for required repositories.
     *
     * @param productRepository  Repository for product data operations.
     * @param customerRepository Repository for customer data operations.
     */
    public ProductController(ProductRepository productRepository, CustomerRepository customerRepository) {
        this.productRepository = productRepository;
        this.customerRepository = customerRepository;
    }

    /**
     * Displays a list of all products belonging to the currently logged-in customer.
     * Redirects to login page if the user is unauthenticated.
     *
     * @param model Model object for passing data to the view layer.
     * @param auth  Authentication object containing logged-in user details.
     * @return View name for displaying products or redirect to login if unauthorized.
     */
    @GetMapping("/products")
    public String listProducts(Model model, Authentication auth) {
        String username = auth.getName();
        Customer customer = customerRepository.findByUsername(username).orElse(null);

        if (customer == null) {
            logger.warn("Unauthorized access attempt to '/products' by username: {}", username);
            return "redirect:/login";
        }

        List<Product> products = productRepository.findByCustomer(customer);
        model.addAttribute("products", products);

        logger.info("Listed {} products for user '{}'", products.size(), username);
        return "products";
    }

    /**
     * Shows the product creation form with an empty product object.
     *
     * @param model Model to bind the product form data.
     * @return View name for product form page.
     */
    @GetMapping({"/", "/product-form"})
    public String showProductForm(Model model) {
        model.addAttribute("product", new Product());
        return "product-form";
    }

    /**
     * Handles saving or updating a product submitted via the form.
     * Validates ownership before updating existing products to prevent unauthorized modifications.
     * Associates new products with the logged-in customer.
     * Catches and logs exceptions to prevent application crashes.
     *
     * @param product Product entity populated from form data.
     * @param auth    Authentication object containing logged-in user details.
     * @param model   Model for passing error messages back to the view.
     * @return Redirect to product listing page on success, or reload product form with errors.
     */
    @PostMapping("/save")
    public String saveProduct(@ModelAttribute("product") Product product, Authentication auth, Model model) {
        String username = auth.getName();
        Customer customer = customerRepository.findByUsername(username).orElse(null);

        if (customer == null) {
            logger.warn("Unauthorized save attempt by username: {}", username);
            return "redirect:/login";
        }

        try {
            if (product.getId() != null) {
                // Handle update of existing product
                Optional<Product> existingProduct = productRepository.findById(product.getId());

                if (existingProduct.isPresent()) {
                    Product dbProduct = existingProduct.get();

                    // Verify ownership before allowing update
                    if (!dbProduct.getCustomer().getUsername().equals(username)) {
                        logger.warn("Unauthorized update attempt by user '{}' on product ID {}", username, product.getId());
                        model.addAttribute("error", "You are not authorized to update this product.");
                        return "product-form";
                    }

                    // Update product details
                    dbProduct.setName(product.getName());
                    dbProduct.setPrice(product.getPrice());
                    dbProduct.setQty(product.getQty());

                    productRepository.save(dbProduct);
                    logger.info("User '{}' updated product with ID {}", username, product.getId());
                } else {
                    logger.warn("Attempt to update non-existent product ID {} by user '{}'", product.getId(), username);
                    model.addAttribute("error", "Product not found.");
                    return "product-form";
                }
            } else {
                // Handle new product creation
                product.setCustomer(customer);
                productRepository.save(product);
                logger.info("User '{}' created new product '{}'", username, product.getName());
            }
        } catch (Exception e) {
            logger.error("Exception occurred while saving product for user '{}': {}", username, e.getMessage());
            model.addAttribute("error", "An unexpected error occurred. Please try again.");
            return "product-form";
        }

        // Redirect to product listing page on successful save
        return "redirect:/products";
    }

    /**
     * Shows the edit form populated with an existing product's details.
     * Restricts access to the product owner only.
     *
     * @param id    ID of the product to edit.
     * @param model Model to bind existing product data.
     * @param auth  Authentication object containing logged-in user details.
     * @return View name for product form or redirect to product listing if unauthorized.
     */
    @GetMapping("/edit")
    public String editProduct(@RequestParam("id") Integer id, Model model, Authentication auth) {
        Optional<Product> optionalProduct = productRepository.findById(id);
        String username = auth.getName();

        if (optionalProduct.isEmpty()) {
            logger.warn("User '{}' attempted to edit non-existent product ID {}", username, id);
            return "redirect:/products";
        }

        Product product = optionalProduct.get();

        if (!product.getCustomer().getUsername().equals(username)) {
            logger.warn("Unauthorized edit attempt by user '{}' on product ID {}", username, id);
            return "redirect:/products";
        }

        model.addAttribute("product", product);
        logger.info("User '{}' is editing product ID {}", username, id);
        return "product-form";
    }

    /**
     * Deletes the specified product if owned by the logged-in customer.
     * Prevents unauthorized deletion attempts.
     *
     * @param id   ID of the product to delete.
     * @param auth Authentication object containing logged-in user details.
     * @return Redirect to the product listing page.
     */
    @GetMapping("/delete")
    public String deleteProduct(@RequestParam("id") Integer id, Authentication auth) {
        Optional<Product> optionalProduct = productRepository.findById(id);
        String username = auth.getName();

        if (optionalProduct.isPresent()) {
            Product product = optionalProduct.get();

            if (product.getCustomer().getUsername().equals(username)) {
                productRepository.delete(product);
                logger.info("User '{}' deleted product ID {}", username, id);
            } else {
                logger.warn("Unauthorized deletion attempt by user '{}' on product ID {}", username, id);
            }
        } else {
            logger.warn("User '{}' attempted to delete non-existent product ID {}", username, id);
        }

        return "redirect:/products";
    }
}
