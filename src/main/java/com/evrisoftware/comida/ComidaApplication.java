package com.evrisoftware.comida;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ComidaApplication {

    public static void main(String[] args) {
        // Look for application.yaml in config/ or current directory by default
        // The spring.config.location can be overridden via command line
        SpringApplication.run(ComidaApplication.class, args);
    }

}
