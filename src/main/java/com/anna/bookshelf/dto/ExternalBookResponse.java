package com.anna.bookshelf.dto;

import com.anna.bookshelf.dto.external.GoogleBooksResponse;
import java.util.List;

public record ExternalBookResponse(
    String googleBookId,
    String title,
    List<String> googleBookAuthors,
    String publisher,
    String publishedDate,
    String description,
    List<GoogleBooksResponse.GoogleIndustryIdentifier> identifiers
) {

}

