package com.anna.bookshelf.dto;

import com.anna.bookshelf.model.Genre;
import java.util.Map;

public record StatisticsResponse(
    long totalBooks,
    Map<String, Long> numOfBooksForReadingStatus,
    Map<Genre, Long> numOfBooksForGenre,
    Map.Entry<Genre, Long> topGenre
) {

}
