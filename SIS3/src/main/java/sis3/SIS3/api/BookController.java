package sis3.SIS3.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import sis3.SIS3.api.dto.BookDto;
import sis3.SIS3.api.dto.CreateBookRequestDto;
import sis3.SIS3.service.BookService;

import java.util.List;
import java.util.UUID;

@RestController
public class BookController {
    @Autowired
    BookService bookService;

    @PostMapping("/book/create")
    public UUID createBook(@RequestBody CreateBookRequestDto dto){
        return bookService.createBook(
                dto.title(),
                dto.author(),
                dto.year()
        );
    }

    @GetMapping("/book/{id  }")
    public BookDto getBook(@PathVariable UUID id){
        return bookService.findById(id);
    }
    @GetMapping("/book/all/title/{title}")
    public List<BookDto> findAllByTitle(@PathVariable String title){
        return bookService.findAllByTitle(title);
    }
    @GetMapping("/book/all")
    public List<BookDto> findAll(){
        return bookService.findAll();
    }

}
