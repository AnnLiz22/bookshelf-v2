package com.anna.bookshelf.controller;

import com.anna.bookshelf.dto.BookResponse;
import com.anna.bookshelf.dto.ExternalBookResponse;
import com.anna.bookshelf.dto.ImportBookRequest;
import com.anna.bookshelf.service.ExternalBookService;
import com.anna.bookshelf.service.GoogleBookService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/external-books")
public class ExternalBookController {

  private final GoogleBookService googleBookService;
  private final ExternalBookService externalBookService;

  public ExternalBookController(GoogleBookService googleBookService,
                                ExternalBookService externalBookService) {
    this.googleBookService = googleBookService;
    this.externalBookService = externalBookService;
  }

  @GetMapping("/search")
  public ResponseEntity<List<ExternalBookResponse>> searchBooks(@RequestParam String query){
    List<ExternalBookResponse> books = googleBookService.searchBooks(query);
    return ResponseEntity.ok(books);
  }

  @PostMapping("/import")
  public ResponseEntity<BookResponse> importBook(
      @RequestBody ImportBookRequest bookRequest) {

    BookResponse savedBook = externalBookService.importBook(bookRequest.googleBookId());

    return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(savedBook);
  }
}