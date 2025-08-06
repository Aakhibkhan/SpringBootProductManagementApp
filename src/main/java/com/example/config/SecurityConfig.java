package com.example.config;

import com.example.service.CustomCustomerDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Spring Security Configuration.
 * <p>
 * Configures authentication, authorization, and security filter chain.
 * Uses custom user details service and password encoder.
 * </p>
 */
@Configuration
public class SecurityConfig {

    private final CustomCustomerDetailsService customCustomerDetailsService;

    /**
     * Constructor-based dependency injection of custom user details service.
     */
    public SecurityConfig(CustomCustomerDetailsService customCustomerDetailsService) {
        this.customCustomerDetailsService = customCustomerDetailsService;
    }

    /**
     * Defines BCryptPasswordEncoder bean.
     * <p>
     * BCrypt is a strong hashing function suitable for password encoding.
     * </p>
     *
     * @return PasswordEncoder instance
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Configures the security filter chain.
     * <p>
     * - Disables CSRF protection (note: enable in production with CSRF tokens).
     * - Permits public access to signup, login, and static resources.
     * - Requires authentication for all other requests.
     * - Configures form-based login with a custom login page and redirects.
     * - Configures logout URL and success redirection.
     * </p>
     *
     * @param http HttpSecurity to configure
     * @return SecurityFilterChain instance
     * @throws Exception if configuration fails
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf().disable() // CSRF disabled for simplicity; enable in production
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/signup", "/login", "/css/**", "/js/**").permitAll()
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .permitAll()
                .defaultSuccessUrl("/products?loginSuccess", true)
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );

        return http.build();
    }

    /**
     * Exposes AuthenticationManager bean for authentication processes.
     *
     * @param authConfig AuthenticationConfiguration provided by Spring Security
     * @return AuthenticationManager instance
     * @throws Exception if authentication manager retrieval fails
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }
}
