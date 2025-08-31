package org.example.bookstoredemo.ds;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Getter
@Setter
@AllArgsConstructor
public class CartItem {
    private Long itemId;
    private String title;
    private double price;
    private String authorName;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CartItem cartItem)) return false;
        return Double.compare(getPrice(), cartItem.getPrice()) == 0 && Objects.equals(getItemId(), cartItem.getItemId()) && Objects.equals(getTitle(), cartItem.getTitle()) && Objects.equals(getAuthorName(), cartItem.getAuthorName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getItemId(), getTitle(), getPrice(), getAuthorName());
    }
}
