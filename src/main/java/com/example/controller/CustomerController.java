package com.example.controller;

import com.example.entity.Customer;
import com.example.service.CustomCustomerDetailsService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;

/**
 * Controller responsible for handling customer-related actions
 * such as user registration (signup) and rendering the login page.
 * <p>
 * This controller manages form display and processing, including
 * validation and password encryption before persisting customer data.
 * </p>
 */
@Controller
public class CustomerController {

    @Autowired
    private CustomCustomerDetailsService customerService;

    /**
     * Displays the signup form to the user.
     * 
     * @param model Spring Model to bind form data attributes
     * @return logical view name for the signup page
     */
    @GetMapping("/signup")
    public String showSignupForm(Model model) {
        // Bind an empty Customer object to the form
        model.addAttribute("customer", new Customer());
        return "signup";
    }

    /**
     * Handles the submission of the signup form.
     * Validates form input, encodes the password securely,
     * assigns the default user role, and saves the customer.
     * 
     * @param customer    Customer object bound with form data
     * @param result      BindingResult holding validation errors (if any)
     * @return redirect to login page on success, or back to signup form on errors
     */
    @PostMapping("/signup")
    public String signup(@Valid @ModelAttribute("customer") Customer customer,
                         BindingResult result) {
        if (result.hasErrors()) {
            // Return to signup page if validation errors are present
            return "signup";
        }

        // Encrypt password using BCrypt before saving for security
        customer.setPassword(new BCryptPasswordEncoder().encode(customer.getPassword()));

        // Set the default role for new customers
        customer.setRole("ROLE_USER");

        // Persist the customer data using the service layer
        customerService.save(customer);

        // Redirect to login page with a signup success flag
        return "redirect:/login?signupSuccess";
    }

    /**
     * Displays the login page to the user.
     * 
     * @return logical view name for the login page
     */
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }
}
