package com.java.logindeusuarios.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UsuarioDtoRequest(@NotBlank String name, @Email @NotBlank String email, @NotBlank String password) {
}
