package com.projeto.loja;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@ComponentScan(basePackages = "com.projeto")
@SpringBootApplication
@EntityScan(basePackages = {"com.projeto.domains","com.projeto.domains.enums"})
@EnableJpaRepositories(basePackages = "com.projeto.repositories")
public class LojaApplication {
    public static void main(String[] args) {
        SpringApplication.run(LojaApplication.class, args);
    }
}