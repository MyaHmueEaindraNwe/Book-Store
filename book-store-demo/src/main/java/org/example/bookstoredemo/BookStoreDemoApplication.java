package org.example.bookstoredemo;

import lombok.RequiredArgsConstructor;
import org.example.bookstoredemo.dao.AuthorDao;
import org.example.bookstoredemo.dao.BookDao;
import org.example.bookstoredemo.entity.Author;
import org.example.bookstoredemo.entity.Book;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@SpringBootApplication
@RequiredArgsConstructor
public class BookStoreDemoApplication {
    private final BookDao bookDao;
    //Author(String firstName, String lastName, LocalDate birthDate, String email, String phoneNumber) {
    //public Book(String title, String imgUrl, double price, String genre, LocalDate publishDate)
    @Bean @Transactional  @Profile("dev")
    public ApplicationRunner runner(AuthorDao authorDao){
        return args -> {
            Author author1=new Author("John","Doe", LocalDate.of(1933,03,22),
                    "johndoe@gmail.com","55-555-55");
            Author author2=new Author("Charles","Dickens",LocalDate.of(1830,4,11),
                    "charles@gmail.com","55-555-55");
            Book book1=new Book("Oliver Twist","https://picsum.photos/id/237/200/300",30.5,"classic novel",
                    LocalDate.of(1839,3,11));
            Book book2=new Book("David Copperfield","https://picsum.photos/id/247/200/300",32.5,"classic novel",
                    LocalDate.of(1850,3,11));
            Book book3=new Book("Bleak House","https://picsum.photos/id/227/200/300",30.5,"classic novel",
                    LocalDate.of(1853,3,11));
            Book book4=new Book("Hard Times","https://picsum.photos/id/238/200/300",31.5,"classic novel",
                    LocalDate.of(1839,3,11));
            Book book5=new Book("A Tale of Two Cities","https://picsum.photos/id/237/200/300",30.5,"classic novel",
                    LocalDate.of(1859,3,11));
            Book book6=new Book("Great Expectations","https://picsum.photos/id/250/200/300",33.5,"classic novel",
                    LocalDate.of(1861,3,11));

            author1.addBook(book1);
            author1.addBook(book2);
            author1.addBook(book3);
            author2.addBook(book4);
            author2.addBook(book5);
            author2.addBook(book6);

            authorDao.save(author1);
            authorDao.save(author2);

        };
    }

    public static void main(String[] args) {
        SpringApplication.run(BookStoreDemoApplication.class, args);
    }

}
