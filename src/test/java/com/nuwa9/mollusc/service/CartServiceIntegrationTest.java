package com.nuwa9.mollusc.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.nuwa9.mollusc.model.Cart;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Transactional
public class CartServiceIntegrationTest {

  @Autowired private CartService cartService;

  private Cart cart;

  @BeforeEach
  void beforeEach() {
    cart = new Cart();

    cart.setUserId(UUID.randomUUID());
    cart.setProductId(UUID.randomUUID());
    cart.setQuantity(ThreadLocalRandom.current().nextInt(1, 10));
  }

  @Test
  void findAllCarts_shouldReturnCarts() {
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
  void findCartById_shouldReturnCart() {
    UUID uuid = cartService.saveCart(cart).getId();
    Optional<Cart> fetchedCart = cartService.findById(uuid);

    fetchedCart.ifPresent(presentCartItem -> assertThat(cart).isEqualTo(presentCartItem));
  }

  @Test
  void findByUserId_shouldReturnCart() {
    Cart savedCart = cartService.saveCart(cart);
    Cart fetchedCart = cartService.findByUserId(cart.getUserId()).getFirst();

    assertThat(savedCart.getId()).isNotNull();
    assertThat(cart).isEqualTo(fetchedCart);
  }

  @Test
  void findByProductId_shouldReturnCart() {
    Cart savedCart = cartService.saveCart(cart);
    Cart fetchedCart = cartService.findByProductId(cart.getProductId()).getFirst();

    assertThat(savedCart.getId()).isNotNull();
    assertThat(cart).isEqualTo(fetchedCart);
  }
}
