package com.hibernate_spring_boot_log4j2_view_binding_parameters;

import com.hibernate_spring_boot_log4j2_view_binding_parameters.service.BookstoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class HibernateSpringBootLog4j2ViewBindingParametersApplication {

    @Autowired private BookstoreService bookstoreService;

    public static void main(String[] args) {
        SpringApplication.run(HibernateSpringBootLog4j2ViewBindingParametersApplication.class, args);
    }

    @Bean
    public ApplicationRunner init() {
        return args -> {
            bookstoreService.persistAuthor();
            bookstoreService.displayAuthor();
        };
    }
}
