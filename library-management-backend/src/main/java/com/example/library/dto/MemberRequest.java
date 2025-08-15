package com.example.library.dto;

import jakarta.validation.constraints.*;

public record MemberRequest(
        @NotBlank String fullName,
        @Email @NotBlank String email
) { }