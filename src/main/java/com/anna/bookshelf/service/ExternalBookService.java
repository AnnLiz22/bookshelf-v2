package com.anna.bookshelf.service;

import com.anna.bookshelf.dto.BookResponse;
import com.anna.bookshelf.dto.ExternalBookResponse;
import com.anna.bookshelf.dto.external.GoogleBooksResponse;
import com.anna.bookshelf.exception.DuplicateResourceException;
import com.anna.bookshelf.model.Book;
import com.anna.bookshelf.model.Author;
import com.anna.bookshelf.model.Genre;
import com.anna.bookshelf.model.ReadingStatus;
import com.anna.bookshelf.repository.AuthorRepository;
import com.anna.bookshelf.repository.BookRepository;
import org.springframework.stereotype.Service;

@Service
public class ExternalBookService {

  private final BookRepository bookRepository;
  private final AuthorRepository authorRepository;
  private final GoogleBookService googleBookService;

  public ExternalBookService(BookRepository bookRepository, AuthorRepository authorRepository,
                             GoogleBookService googleBookService) {
    this.bookRepository = bookRepository;
    this.authorRepository = authorRepository;
    this.googleBookService = googleBookService;
  }

  public BookResponse importBook(String bookId) {

    ExternalBookResponse googleBook = googleBookService.getBookById(bookId);
    String title = googleBook.title();
    String authorName = googleBook.googleBookAuthors().get(0);

    Author author ;
    if(authorRepository.existsByName(authorName)) {
      author = authorRepository.findAuthorByName(authorName);
    } else {
      author = authorRepository.save(new Author(authorName));
    }

    String isbn = googleBook.identifiers().stream()
        .filter(identifier -> identifier.type().equals("ISBN_13"))
        .map(GoogleBooksResponse.GoogleIndustryIdentifier::identifier)
        .findFirst()
        .orElseGet(() -> googleBook.identifiers().stream()
            .filter(identifier -> identifier.type().equals("ISBN_10"))
            .map(GoogleBooksResponse.GoogleIndustryIdentifier::identifier)
            .findFirst()
            .orElse(null));

    if (isbn != null && bookRepository.existsByIsbn(isbn)) {
      throw new DuplicateResourceException(
          "Book with ISBN: " + isbn + " already exists."
      );
    }

    int year = extractYear(googleBook.publishedDate());

        Book book = new Book(
        title,
        author,
        Genre.OTHER,
        year,
        isbn
    );

    book.setReadingStatus(ReadingStatus.WANT_TO_READ);

    Book savedBook = bookRepository.save(book);

    return new BookResponse(savedBook);
  }

  //helper
  private int extractYear(String publishedDate) {
    if (publishedDate == null || publishedDate.length() < 4) {
      throw new IllegalArgumentException("Publication year is missing.");
    }

    return Integer.parseInt(publishedDate.substring(0, 4));
  }
}
