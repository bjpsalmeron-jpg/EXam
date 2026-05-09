package com.ejemplo.microservicio_libros.service;

import com.ejemplo.microservicio_libros.model.Libro;

import java.util.List;
import java.util.Optional;

public interface LibroService {

    List<Libro> listarTodos();

    Optional<Libro> buscarPorId(Long id);

    Libro crear(Libro libro);
}