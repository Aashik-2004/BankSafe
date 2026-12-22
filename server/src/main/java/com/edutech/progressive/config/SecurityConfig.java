package com.edutech.progressive.config;

import com.edutech.progressive.jwt.JwtRequestFilter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;

import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    private final UserDetailsService userDetailsService;

    private final JwtRequestFilter jwtRequestFilter;

    private final PasswordEncoder passwordEncoder;

    @Autowired
    public SecurityConfig(
            UserDetailsService userDetailsService,
            JwtRequestFilter jwtRequestFilter,
            PasswordEncoder passwordEncoder) {

        this.userDetailsService = userDetailsService;
        this.jwtRequestFilter = jwtRequestFilter;
        this.passwordEncoder = passwordEncoder;
    }

    @Bean
    public AuthenticationManager authenticationManagerBean() {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider();

        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);

        return new ProviderManager(provider);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
            .cors(cors -> {})
            .csrf(csrf -> csrf.disable())

            .sessionManagement(session ->
                    session.sessionCreationPolicy(
                            SessionCreationPolicy.STATELESS))

            .authenticationManager(authenticationManagerBean())

            .exceptionHandling(exception ->
                    exception.authenticationEntryPoint(
                            new HttpStatusEntryPoint(
                                    HttpStatus.UNAUTHORIZED)))

            .formLogin(form -> form.disable())
            .httpBasic(basic -> basic.disable())

            .authorizeHttpRequests(auth -> auth

                .mvcMatchers(HttpMethod.OPTIONS, "/**")
                    .permitAll()

                .mvcMatchers(HttpMethod.POST,
                        "/customer/register",
                        "/customer/login")
                    .permitAll()

                // Global customer/account/transaction listings
                .mvcMatchers(HttpMethod.GET,
                        "/customers",
                        "/customers/fromArrayList",
                        "/customers/fromArrayList/all",
                        "/accounts",
                        "/accounts/sortedByBalance",
                        "/transactions")
                    .hasAuthority("ADMIN")

                // Individual customer/account/transaction access
                .mvcMatchers(HttpMethod.GET,
                        "/customers/{customerId}",
                        "/customers/{customerId}/transactions",
                        "/accounts/{accountId}",
                        "/accounts/user/{userId}",
                        "/transactions/{transactionId}",
                        "/transactions/user/{customerId}")
                    .hasAnyAuthority("ADMIN", "USER")

                // Users can update their own customer details
                .mvcMatchers(HttpMethod.PUT,
                        "/customers/{customerId}")
                    .hasAnyAuthority("ADMIN", "USER")

                // Users can perform transactions
                .mvcMatchers(HttpMethod.POST,
                        "/transactions")
                    .hasAnyAuthority("ADMIN", "USER")

                // All other operations require ADMIN
                .anyRequest().hasAuthority("ADMIN")
            )

            .addFilterBefore(
                    jwtRequestFilter,
                    UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}