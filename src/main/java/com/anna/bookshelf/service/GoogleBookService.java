package com.anna.bookshelf.service;

import com.anna.bookshelf.client.GoogleBooksClient;
import com.anna.bookshelf.dto.ExternalBookResponse;
import com.anna.bookshelf.dto.external.GoogleBooksResponse;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class GoogleBookService {

private final GoogleBooksClient googleBooksClient;

  public GoogleBookService(GoogleBooksClient googleBooksClient) {
    this.googleBooksClient = googleBooksClient;
  }

  public List<ExternalBookResponse> searchBooks(String query){
    GoogleBooksResponse booksResponse = googleBooksClient.searchBooks(query);

    if(booksResponse==null || booksResponse.items() == null){
      return List.of();
    }
    return booksResponse.items().stream()
        .map(this::mapToExternalBookResponse)
        .toList();
  }

  public ExternalBookResponse getBookById(String googleBookId){
    GoogleBooksResponse.GoogleBookItem item = googleBooksClient.getBookById(googleBookId);
    return mapToExternalBookResponse(item);
  }

  private ExternalBookResponse mapToExternalBookResponse(GoogleBooksResponse.GoogleBookItem item){
    GoogleBooksResponse.GoogleVolumeInfo volume = item.volumeInfo();

    return new ExternalBookResponse(
        item.id(),
        volume.title(),
        volume.authors(),
        volume.publisher(),
        volume.publishedDate(),
        volume.description(),
        volume.industryIdentifiers()
    );
  }
}
