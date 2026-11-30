package com.shopease.service;

import com.shopease.exception.PaymentFailedException;
import com.shopease.exception.ShopException;
import com.shopease.model.Customer;
import com.shopease.model.Order;
import com.shopease.payment.WalletPayment;
import com.shopease.repository.InMemoryOrderRepository;
import com.shopease.repository.InMemoryProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OrderServiceTest {
    private ProductService productService;
    private CartService cartService;
    private OrderService orderService;
    private Customer customer;

    @BeforeEach
    void setUp() {
        productService = new ProductService(new InMemoryProductRepository());
        cartService = new CartService(productService);
        orderService = new OrderService(productService, new InMemoryOrderRepository());
        customer = new Customer(1, "Test User", "test@shopease.com", "secret123");
    }

    @Test
    void placeOrder_reducesStockAndClearsCart() {
        cartService.addToCart(1, 2); // Laptop: stock 10
        Order order = orderService.placeOrder(customer, cartService.getCart(), new WalletPayment(5000));

        assertEquals(8, productService.getProductById(1).getStock());
        assertTrue(cartService.getCart().isEmpty());
        assertEquals(1799.98, order.getTotal(), 0.001);
    }

    @Test
    void placeOrder_emptyCart_throwsException() {
        assertThrows(ShopException.class,
                () -> orderService.placeOrder(customer, cartService.getCart(), new WalletPayment(100)));
    }

    @Test
    void placeOrder_failedPayment_keepsStockAndCart() {
        cartService.addToCart(1, 1); // Laptop: 899.99
        assertThrows(PaymentFailedException.class,
                () -> orderService.placeOrder(customer, cartService.getCart(), new WalletPayment(100)));

        assertEquals(10, productService.getProductById(1).getStock());
        assertFalse(cartService.getCart().isEmpty());
    }
}