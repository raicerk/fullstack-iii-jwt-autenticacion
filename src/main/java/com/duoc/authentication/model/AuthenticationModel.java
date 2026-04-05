package com.duoc.authentication.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthenticationModel {

    @NotBlank(message = "El nombre de usuario no puede estar en blanco")
    @NotNull(message = "El nombre de usuario es obligatorio")
    private String username;

    @NotBlank(message = "La contraseña no puede estar en blanco")
    @NotNull(message = "La contraseña es obligatorio")
    private String password;

}
