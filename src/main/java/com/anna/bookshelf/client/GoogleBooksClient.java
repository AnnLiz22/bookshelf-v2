package com.anna.bookshelf.client;

import com.anna.bookshelf.dto.external.GoogleBooksResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class GoogleBooksClient {

  private final RestClient restClient;

  public GoogleBooksClient(RestClient googleBooksrestClient) {
    this.restClient = googleBooksrestClient;
  }

  public GoogleBooksResponse searchBooks(String query){
    return restClient.get()
        .uri(uriBuilder -> uriBuilder
            .path("/volumes")
            .queryParam("q", query)
            .build())
        .retrieve()
        .body(GoogleBooksResponse.class);
  }

  public GoogleBooksResponse.GoogleBookItem getBookById(String googleBookId){
    return restClient.get()
        .uri("/volumes/{id}", googleBookId)
        .retrieve()
        .body(GoogleBooksResponse.GoogleBookItem.class);

  }
}
