package com.nuwa9.mollusc.service;

import com.nuwa9.mollusc.model.Cart;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
public class CartServiceIntegrationTest {

    @Autowired
    private CartService cartService;

    private Cart cart;

    @BeforeEach
    void beforeEach() {
        cart = new Cart();

        cart.setUserId(UUID.randomUUID());
        cart.setProductId(UUID.randomUUID());
        cart.setQuantity(ThreadLocalRandom.current().nextInt(1, 10));
    }

    @Test
    void findAllCarts_ShouldReturnCarts() {
        Cart otherCart = new Cart();
        otherCart.setUserId(UUID.randomUUID());
        otherCart.setProductId(UUID.randomUUID());
        otherCart.setQuantity(ThreadLocalRandom.current().nextInt(1, 10));

        cartService.saveCart(cart);
        cartService.saveCart(otherCart);

        List<Cart> fetchedCarts = cartService.findAll();
        assertThat(fetchedCarts.size()).isEqualTo(2);
    }

    @Test
    void findCartById_ShouldReturnCart() {
        UUID uuid = cartService.saveCart(cart).getId();
        Optional<Cart> fetchedCart = cartService.findById(uuid);

        fetchedCart.ifPresent(presentCartItem -> {
            assertThat(presentCartItem.getUserId()).isEqualTo(cart.getUserId());
            assertThat(presentCartItem.getQuantity()).isEqualTo(cart.getQuantity());
            assertThat(presentCartItem.getProductId()).isEqualTo(cart.getProductId());
        });
    }

    @Test
    void findByUserId_ShouldReturnCart() {
        Cart savedCart = cartService.saveCart(cart);
        Cart fetchedCart = cartService.findByUserId(cart.getUserId()).getFirst();

        assertThat(savedCart.getId()).isNotNull();
        assertThat(fetchedCart.getProductId()).isEqualTo(cart.getProductId());
        assertThat(fetchedCart.getQuantity()).isEqualTo(cart.getQuantity());
        assertThat(fetchedCart.getUserId()).isEqualTo(cart.getUserId());
    }

    @Test
    void findByProductId_ShouldReturnCart() {
        cartService.saveCart(cart);

        Cart fetchedCart = cartService.findByProductId(cart.getProductId()).getFirst();

        assertThat(fetchedCart.getProductId()).isEqualTo(cart.getProductId());
        assertThat(fetchedCart.getQuantity()).isEqualTo(cart.getQuantity());
        assertThat(fetchedCart.getUserId()).isEqualTo(cart.getUserId());
    }
}
