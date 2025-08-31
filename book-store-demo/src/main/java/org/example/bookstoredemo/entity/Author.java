package org.example.bookstoredemo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private String email;
    private String phoneNumber;
    @OneToMany(mappedBy = "author",
    cascade = CascadeType.ALL,
    orphanRemoval = true)
    private List<Book> books=
            new ArrayList<Book>();

    public void addBook(Book book) {
        book.setAuthor(this);
        books.add(book);
    }

    public Author(String firstName, String lastName, LocalDate birthDate, String email, String phoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }
}
