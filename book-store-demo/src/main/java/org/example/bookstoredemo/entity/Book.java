package org.example.bookstoredemo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String imgUrl;
    private double price;
    private String genre;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate publishDate;
    @ManyToOne
    private Author author;

    public Book(String title, String imgUrl, double price, String genre, LocalDate publishDate) {
        this.title = title;
        this.imgUrl = imgUrl;
        this.price = price;
        this.genre = genre;
        this.publishDate = publishDate;
    }


}
