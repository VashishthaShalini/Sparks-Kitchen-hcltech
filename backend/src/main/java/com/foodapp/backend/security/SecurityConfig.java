package com.foodapp.backend.security;

import org.springframework.context.annotation.*;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.*;
import org.springframework.security.web.SecurityFilterChain;

@Configuration

public class SecurityConfig {

    private final JwtFilter jwtFilter;

    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http     .cors(cors -> {}) 
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth

                		// 🔥 Allow preflight
                	    .requestMatchers(org.springframework.http.HttpMethod.OPTIONS, "/**").permitAll()
                	    .requestMatchers("/auth/**").permitAll()

                	    // Public GET
                	    .requestMatchers(org.springframework.http.HttpMethod.GET,
                	            "/categories",
                	            "/categories/**",
                	            "/foods",
                	            "/foods/**"
                	    ).permitAll()

                	    // Auth APIs public

                	    // Admin only for creating
                	    .requestMatchers(org.springframework.http.HttpMethod.POST,
                	    		"/categories",
                	            "/categories/**",
                	            "/foods",
                	            "/foods/**"
                	    ).hasRole("ADMIN")
                	    
                	    // User only for orders
                	    .requestMatchers("/orders/**",
                	    		"/orders",
                	    		"/cart",
                	    		"/cart/**")
                	    .hasRole("USER")

                	    // Everything else authenticated
                	    .anyRequest().authenticated()
                	)
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .addFilterBefore(jwtFilter,
                        org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}