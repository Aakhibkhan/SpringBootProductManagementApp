package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Spring Boot Application.
 * <p>
 * Responsibilities:
 * <ul>
 *   <li>Bootstraps the Spring Boot application context.</li>
 *   <li>Starts the embedded Tomcat server.</li>
 *   <li>Initializes all configured Spring Beans.</li>
 * </ul>
 * 
 * <p>Run this class as a Java application to start the server.</p>
 */
@SpringBootApplication
public class SpringBootProductManagementApp {

    /**
     * Main method – JVM entry point.
     * 
     * @param args command-line arguments (optional)
     */
    public static void main(String[] args) {
        // Launches the Spring Boot application
        SpringApplication.run(SpringBootProductManagementApp.class, args);
    }
}
