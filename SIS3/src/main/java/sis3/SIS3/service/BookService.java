package sis3.SIS3.service;


import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sis3.SIS3.api.dto.BookDto;
import sis3.SIS3.domain.Book;
import sis3.SIS3.repository.BookRepository;

import java.util.List;
import java.util.UUID;

@Slf4j

@Service
@AllArgsConstructor
@NoArgsConstructor
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    public UUID createBook(
        String title,
        String author,
        String year
    ){
        Book book = Book.builder()
                .title(title)
                .author(author)
                .year(year)
                .build();

        bookRepository.save(book);
        log.info("Book with title {} author {} and year {} saved", title, author, year);
        return book.getId();

    }

    public BookDto findById(UUID id) {
        Book book =  bookRepository.findById(id).orElseThrow();

        return BookDto.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .year(book.getYear())
                .build();
    }

    public List<BookDto> findAllByTitle(String title) {
        return bookRepository.findAllByTitle(title).stream().map(
                book -> BookDto.builder()
                        .id(book.getId())
                        .title(book.getTitle())
                        .author(book.getAuthor())
                        .year(book.getYear())
                        .build())
                .toList();

    }

    public List<BookDto> findAll(){
        return bookRepository.findAll()
                .stream()
                .map(book -> BookDto.builder()
                        .id(book.getId())
                        .title(book.getTitle())
                        .author(book.getAuthor())
                        .year(book.getYear())
                        .build())
                .toList();
    }

}
