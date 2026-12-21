package com.citalocal.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

public record ClientRequest(

        @NotBlank(message = "Nombre no valido")
        String firstName,
        @NotBlank(message = "Apellido no valido")
        String lastName,
        @Email(message = "Formato Email no valido")
        @NotBlank (message = "Email es obligatorio")
        String email,
        @NotBlank (message = "Telefono no valido")
        String phone,
        @NotNull(message = "Fecha de cumpleaños no valida")
        LocalDate birthDate
) {
}
