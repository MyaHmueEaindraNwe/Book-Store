package org.example.bookstoredemo.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter @Setter
public class BookDto {
    private Long id;
    private String title;
    private String imgUrl;
    private double price;
    private String genre;
    private LocalDate publishDate;
}
