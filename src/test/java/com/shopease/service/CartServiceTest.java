package com.shopease.service;

import com.shopease.exception.InvalidQuantityException;
import com.shopease.exception.OutOfStockException;
import com.shopease.repository.InMemoryProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CartServiceTest {
    private CartService cartService;

    @BeforeEach
    void setUp() {
        cartService = new CartService(new ProductService(new InMemoryProductRepository()));
    }

    @Test
    void addToCart_addsItemAndCalculatesTotal() {
        cartService.addToCart(2, 2); // Headphones: 59.99 x 2
        assertEquals(1, cartService.getCart().getItems().size());
        assertEquals(119.98, cartService.getCart().getTotal(), 0.001);
    }

    @Test
    void addToCart_sameProductTwice_increasesQuantity() {
        cartService.addToCart(6, 1);
        cartService.addToCart(6, 2);
        assertEquals(3, cartService.getCart().getItems().get(0).getQuantity());
    }

    @Test
    void addToCart_outOfStockProduct_throwsException() {
        assertThrows(OutOfStockException.class, () -> cartService.addToCart(3, 1)); // Keyboard: stock 0
    }

    @Test
    void addToCart_zeroQuantity_throwsException() {
        assertThrows(InvalidQuantityException.class, () -> cartService.addToCart(1, 0));
    }
}