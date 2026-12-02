package com.anna.bookshelf.dto.external;

import java.util.List;

public record GoogleBooksResponse(
    Integer totalItems,
    List<GoogleBookItem> items) {

  public record GoogleBookItem(
      String id,
      GoogleVolumeInfo volumeInfo
  ) { }

  public record GoogleVolumeInfo(
      String title,
      List<String> authors,
      String publisher,
      String publishedDate,
      String description,
      List<GoogleIndustryIdentifier> industryIdentifiers
  ) { }

  public record GoogleIndustryIdentifier(
      String type,
      String identifier
  ) { }

}