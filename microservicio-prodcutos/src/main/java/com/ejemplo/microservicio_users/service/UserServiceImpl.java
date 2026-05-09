package com.ejemplo.microservicio_users.service;

import com.ejemplo.microservicio_users.dto.UserDto;
import com.ejemplo.microservicio_users.model.User;
import com.ejemplo.microservicio_users.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements IUserService {

    private final UserRepository repository;

    public UserServiceImpl(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public Page<UserDto> listarTodos(Pageable pageable) {
        return repository.findAll(pageable).map(this::toDto);
    }

    @Override
    public Optional<UserDto> buscarPorId(Long id) {
        return repository.findById(id).map(this::toDto);
    }

    @Override
    public List<UserDto> buscarPorNameOEmail(String query) {
        return repository.buscarPorNameOEmail(query)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public UserDto crear(UserDto dto) {
        return toDto(repository.save(toEntity(dto)));
    }

    @Override
    public Optional<UserDto> actualizar(Long id, UserDto dto) {

        return repository.findById(id).map(existing -> {

            existing.setName(dto.getName());
            existing.setEmail(dto.getEmail());
            existing.setPhone(dto.getPhone());
            existing.setAge(dto.getAge());

            if (dto.getActivo() != null) {
                existing.setActivo(dto.getActivo());
            }

            return toDto(repository.save(existing));
        });
    }

    @Override
    public Optional<UserDto> actualizarParcial(Long id, UserDto dto) {

        return repository.findById(id).map(existing -> {

            if (dto.getName() != null)
                existing.setName(dto.getName());

            if (dto.getEmail() != null)
                existing.setEmail(dto.getEmail());

            if (dto.getPhone() != null)
                existing.setPhone(dto.getPhone());

            if (dto.getAge() != null)
                existing.setAge(dto.getAge());

            if (dto.getActivo() != null)
                existing.setActivo(dto.getActivo());

            return toDto(repository.save(existing));
        });
    }

    @Override
    public boolean eliminar(Long id) {

        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }

        return false;
    }

    // =========================
    // MAPPERS
    // =========================

    private UserDto toDto(User u) {

        UserDto dto = new UserDto();

        dto.setId(u.getId());
        dto.setName(u.getName());
        dto.setEmail(u.getEmail());
        dto.setPhone(u.getPhone());
        dto.setAge(u.getAge());
        dto.setActivo(u.getActivo());

        return dto;
    }

    private User toEntity(UserDto dto) {

        User u = new User();

        u.setName(dto.getName());
        u.setEmail(dto.getEmail());
        u.setPhone(dto.getPhone());
        u.setAge(dto.getAge());

        u.setActivo(dto.getActivo() != null
                ? dto.getActivo()
                : true);

        return u;
    }
}