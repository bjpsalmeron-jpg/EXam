package com.ejemplo.microservicio_libros.service;

import com.ejemplo.microservicio_libros.model.Libro;
import com.ejemplo.microservicio_libros.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroServiceImpl implements LibroService {

    private final LibroRepository repository;

    public LibroServiceImpl(LibroRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Libro> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Optional<Libro> buscarPorId(Long id) {
        return repository.findById(id);
    }

    @Override
    public Libro crear(Libro libro) {
        return repository.save(libro);
    }
}