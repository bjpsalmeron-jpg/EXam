package com.ejemplo.microservicio_users.service;

import com.ejemplo.microservicio_users.dto.UserDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface IUserService {

    Page<UserDto> listarTodos(Pageable pageable);

    Optional<UserDto> buscarPorId(Long id);

    List<UserDto> buscarPorNameOEmail(String query);

    UserDto crear(UserDto dto);

    Optional<UserDto> actualizar(Long id, UserDto dto);

    Optional<UserDto> actualizarParcial(Long id, UserDto dto);

    boolean eliminar(Long id);
}