package com.anna.bookshelf.dto;

import com.anna.bookshelf.model.Genre;

public record ImportBookRequest(
    String googleBookId,
    Genre genre) {
}
