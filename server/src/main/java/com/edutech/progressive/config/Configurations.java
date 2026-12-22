package com.edutech.progressive.config;

import com.edutech.progressive.entity.Customers;
import com.edutech.progressive.jwt.JwtRequestFilter;
import com.fasterxml.jackson.annotation.JsonProperty;

import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class Configurations {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public WebMvcConfigurer corsConfigurer() {

        return new WebMvcConfigurer() {

            @Override
            public void addCorsMappings(CorsRegistry registry) {

                registry.addMapping("/**")
                        .allowedOrigins("*")
                        .allowedHeaders("*")
                        .allowedMethods(
                                "GET", "POST", "PUT",
                                "DELETE", "OPTIONS");
            }
        };
    }

    @Bean
    public FilterRegistrationBean<JwtRequestFilter>
            jwtFilterRegistration(JwtRequestFilter filter) {

        FilterRegistrationBean<JwtRequestFilter> registration =
                new FilterRegistrationBean<>(filter);

        registration.setEnabled(false);

        return registration;
    }

    public abstract static class CustomerPasswordMixin {

        @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
        public abstract String getPassword();
    }

    @Bean
    public Jackson2ObjectMapperBuilderCustomizer
            hideCustomerPassword() {

        return builder -> builder.mixIn(
                Customers.class,
                CustomerPasswordMixin.class);
    }
}