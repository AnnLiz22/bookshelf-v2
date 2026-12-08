package com.anna.bookshelf.dto;

import com.anna.bookshelf.model.Genre;
import jakarta.validation.constraints.NotBlank;

public record ImportBookRequest(
    @NotBlank(message = "Google book id is required.")
    String googleBookId,
    Genre genre) {
}
