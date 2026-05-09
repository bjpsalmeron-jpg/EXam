package com.ejemplo.microservicio_users;

import com.ejemplo.microservicio_users.model.User;
import com.ejemplo.microservicio_users.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryClient
public class UsersApplication {

    public static void main(String[] args) {
        SpringApplication.run(UsersApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(UserRepository repo) {
        return args -> {
            repo.save(new User("Carlos García", "carlos@example.com", "+593987654321", 30));
            repo.save(new User("María López", "maria@example.com", "+593912345678", 25));
            repo.save(new User("Juan Pérez", "juan@example.com", "+593998765432", 35));
            repo.save(new User("Ana Torres", "ana@example.com", "+593991234567", 28));
            repo.save(new User("Luis Mora", "luis@example.com", "+593976543210", 32));
        };
    }
}