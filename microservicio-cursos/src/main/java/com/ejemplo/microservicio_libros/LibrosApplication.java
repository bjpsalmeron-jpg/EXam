package com.ejemplo.microservicio_libros;

import com.ejemplo.microservicio_libros.model.Libro;
import com.ejemplo.microservicio_libros.repository.LibroRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryClient

public class LibrosApplication {

    public static void main(String[] args) {
        SpringApplication.run(LibrosApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(LibroRepository repo) {
        return args -> {
            repo.save(new Libro("Cien años de soledad", "Gabriel García Márquez", "Novela de realismo mágico", 432, "Novela", 29.99));
            repo.save(new Libro("El Principito", "Antoine de Saint-Exupéry", "Historia filosófica y poética", 96, "Infantil", 12.99));
            repo.save(new Libro("1984", "George Orwell", "Novela distópica totalitaria", 328, "Ciencia Ficción", 19.99));
        };
    }
}