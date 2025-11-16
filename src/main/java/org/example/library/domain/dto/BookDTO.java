package org.example.library.domain.dto;

import org.jetbrains.annotations.NotNull;


public record BookDTO(
        Long id,
        @NotBlank String title,
        @NotBlank String author,
        @NotBlank String isbn,
        @NotNull Integer year,
        @NotNull Integer stock
) {


}