package com.example.library.dto;
import jakarta.validation.constraints.*;
public record BookRequest(@NotBlank String title,@NotBlank String isbn,@NotNull @Min(1) Integer publishYear,@NotNull @Positive Integer totalCopies,@NotNull @PositiveOrZero Integer availableCopies,@NotNull @Positive Long authorId) {}
