package org.example.bookstoredemo.controller;

import lombok.RequiredArgsConstructor;
import org.example.bookstoredemo.dto.BookDto;
import org.example.bookstoredemo.entity.Book;
import org.example.bookstoredemo.service.BookService;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@CrossOrigin("*")
@RequestMapping("/api/book")
public class BookApiController {
    private final BookService bookService;

    public BookDto bookDto(Book book) {
       BookDto bookDto = new BookDto();
        BeanUtils.copyProperties(book, bookDto);
        return bookDto;
    }
    @GetMapping
    public List<BookDto> findAllBooks(){
        return bookService.getAllBooks()
                .stream()
                .map(this :: bookDto)
                .collect(Collectors.toList());
    }
    @GetMapping("/{id}")
    public BookDto findBookById(@PathVariable("id") long id) {
        return bookDto(bookService.getBookById(id));
    }
}
