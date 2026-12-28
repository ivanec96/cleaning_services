package com.citalocal.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record ClientRequest(

        @NotBlank(message = "Nombre no valido")
        @Size (min = 2, message = "Minimo dos caracteres")
        String firstName,
        @NotBlank(message = "Apellido no valido")
        String lastName,
        @Email(message = "Formato Email no valido")
        @NotBlank (message = "Email es obligatorio")
        String email,
        @NotBlank (message = "Telefono no valido")
        @Pattern(regexp = "^\\+?[1-9][0-9]{7,14}$",message = "El formato del teléfono no es válido")
        String phone,
        @NotNull(message = "Fecha de cumpleaños no valida")
        @Past(message = "Fecha de nacimiento debe ser anterior al dia de hoy")
        LocalDate birthDate
) {
}
