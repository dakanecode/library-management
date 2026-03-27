package com.library.management.security;

import com.library.management.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {


        private final JwtAuthFilter jwtAuthFilter;
        private final CustomUserDetailsService customUserDetailsService;

        // 1 — Define which endpoints are public and which are protected
        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
            http
                    .csrf(csrf -> csrf.disable())
                    .authorizeHttpRequests(auth -> auth
                            // Public endpoints — no token needed
                            .requestMatchers("/api/v1/auth/**").permitAll()

                            // =======  BOOK END POINTS  ==========
                            .requestMatchers(HttpMethod.POST, "/api/v1/books").hasAnyRole("ADMIN")
                            .requestMatchers(HttpMethod.PUT, "/api/v1/books/**").hasAnyRole("ADMIN")
                            .requestMatchers(HttpMethod.DELETE, "/api/v1/books/**").hasAnyRole("ADMIN")
                            .requestMatchers(HttpMethod.GET, "/api/v1/books/**").hasAnyRole("ADMIN", "USER")
                            .requestMatchers(HttpMethod.GET, "/api/v1/books").hasAnyRole("ADMIN", "USER")

                            // ======== BORROW BOOK  ========
                            .requestMatchers(HttpMethod.POST, "/api/v1/borrow").hasRole("USER")
                            .requestMatchers(HttpMethod.PUT, "/api/v1/borrow/return**").hasRole("USER")
                            .requestMatchers(HttpMethod.DELETE, "/api/v1/borrow/my**").hasRole("USER")
                            .requestMatchers(HttpMethod.GET, "/api/v1/borrow/all**").hasAnyRole("ADMIN")



                            // ==== Everything else needs authentication ====
                            .anyRequest().authenticated()
                    )
                    .sessionManagement(session -> session
                            .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                    )
                    .authenticationProvider(authenticationProvider())
                    .addFilterBefore(jwtAuthFilter,
                            UsernamePasswordAuthenticationFilter.class);

            return http.build();
        }


        // 3 — How to authenticate (check password)
        @Bean
        public AuthenticationProvider authenticationProvider() {
            DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
            provider.setUserDetailsService(customUserDetailsService);
            provider.setPasswordEncoder(passwordEncoder());
            return provider;
        }

        // 4 — Password encoder (BCrypt hashing)
        @Bean
        public PasswordEncoder passwordEncoder() {
            return new BCryptPasswordEncoder();
        }

        // 5 — Authentication manager
        @Bean
        public AuthenticationManager authenticationManager(
                AuthenticationConfiguration config) throws Exception {
            return config.getAuthenticationManager();
        }
}


