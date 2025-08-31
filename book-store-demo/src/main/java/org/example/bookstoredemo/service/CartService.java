package org.example.bookstoredemo.service;

import lombok.RequiredArgsConstructor;
import org.example.bookstoredemo.dao.BookDao;
import org.example.bookstoredemo.ds.CartItem;
import org.example.bookstoredemo.entity.Book;

import org.example.bookstoredemo.util.EntityUtil;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


@Service @SessionScope
@RequiredArgsConstructor
public class CartService {
    private final BookDao bookDao;
    private Set<CartItem> cartItems=new HashSet<>();

    public void deleteItem(long id){
        this.cartItems=cartItems.stream()
                .filter(item -> item.getItemId()!= id)
                .collect(Collectors.toSet());
    }

    public void addToCart(long id) {
        Book book=bookDao.findById(id).get();
        cartItems.add(EntityUtil.toCartItem(book));
    }

    public Set<CartItem> getCartItems() {
        return cartItems;
    }

    public int cartSize(){
        return cartItems.size();
    }
}
