package com.bolkart.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {"com.bolkart"})
@EntityScan(basePackages = {"com.bolkart.data.entity"})
@EnableJpaRepositories(basePackages = {"com.bolkart.data.repository"})
public class BolkartApplication {

    public static void main(String[] args) {
        SpringApplication.run(BolkartApplication.class, args);
    }

}
