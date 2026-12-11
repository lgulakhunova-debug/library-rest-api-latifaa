package com.example.library.dto;
import jakarta.validation.constraints.*;
public record AuthorRequest(@NotBlank String fullName,@Min(1) @Max(2026) Integer birthYear) {}
