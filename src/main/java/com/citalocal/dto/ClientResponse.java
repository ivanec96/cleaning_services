package com.citalocal.dto;

import java.time.LocalDate;

public record ClientResponse (
        String message,
        String firstName,
        String lastName,
        String email,
        String phone,
        LocalDate birthDate
) {
}
