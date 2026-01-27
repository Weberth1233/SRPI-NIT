package com.nitssrpi.NIT_SRPI.controller.dto;

import java.time.LocalDate;

public record UserRequestDTO(String userName,
                             String email,
                             String password,
                             String phoneNumber,
                             LocalDate birthDate,
                             String profession,
                             String fullName,
                             String role,
                             Boolean isEnabled,
                             AddressRequestDTO address) {
}
