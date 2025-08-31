package org.example.bookstoredemo.controller;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.example.bookstoredemo.ds.CartItem;
import org.example.bookstoredemo.entity.Book;
import org.example.bookstoredemo.service.BookService;
import org.example.bookstoredemo.service.CartService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;
    private final CartService cartService;
    /*
    /book/2
    /book?id=2
    /book-detail?id=1
     */
    @GetMapping("/delete-item")
    public String deleteCartItem(@RequestParam("id") Long id) {
        cartService.deleteItem(id);
        return "redirect:/cart-view";
    }
    @GetMapping("/cart-view")
    public String cartView(Model model) {
        model.addAttribute("cartItems",
                cartService.getCartItems());
        return "cartView";
    }
    //book-detail?id=1
    @GetMapping("/book-detail")
    public String bookDetails(@RequestParam("id")long id, Model model) {
        model.addAttribute("book",bookService.getBookById(id));
        return "book";
    }

    @GetMapping("/book-list")
    public String listBooks(Model model) {
        model.addAttribute("books",
                bookService.getAllBooks());
        return "books";
    }

    @GetMapping("/")
    public String index(){
        return "redirect:/home";
    }
    @GetMapping("/home")
    public String home(){
        return "home";
    }
    @GetMapping("/add-to-cart")
    public String addToCart(@RequestParam("id")long id){
        cartService.addToCart(id);
        return "redirect:/book-detail?id="+id;
    }
    @ModelAttribute("cartSize")
    public int cartSize(){
        return cartService.cartSize();
    }
    @ModelAttribute("totalPrice")
    public double totalPrice(){
        return cartService.getCartItems()
                .stream()
                .map(CartItem::getPrice)
                .mapToDouble(Double::doubleValue)
                .sum();
    }
    @ModelAttribute("images")
    public List<String> allImagesLink(){
        return bookService.getAllBooks()
                .stream()
                .map(Book::getImgUrl)
                .collect(Collectors.toUnmodifiableList());
    }
}
