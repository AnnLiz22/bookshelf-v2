package com.anna.bookshelf.controller;

import com.anna.bookshelf.dto.BookResponse;
import com.anna.bookshelf.dto.ExternalBookResponse;
import com.anna.bookshelf.service.ExternalBookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/external-books")
public class ExternalBookController {

  private final ExternalBookService externalBookService;

  public ExternalBookController(ExternalBookService externalBookService) {
    this.externalBookService = externalBookService;
  }
  @PostMapping("/import")
  public ResponseEntity<BookResponse> importBook(
      @RequestBody ExternalBookResponse googleBook) {

    BookResponse savedBook = externalBookService.importBook(googleBook);

    return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(savedBook);
  }
}