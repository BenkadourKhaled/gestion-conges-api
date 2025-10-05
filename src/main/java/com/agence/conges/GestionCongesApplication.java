package com.agence.conges;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class GestionCongesApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestionCongesApplication.class, args);
    }
}
