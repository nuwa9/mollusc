package com.nuwa9.mollusc.controller;

import com.nuwa9.mollusc.model.Cart;
import com.nuwa9.mollusc.service.CartService;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/cart")
public class CartController {

  @Autowired private CartService cartService;

  @GetMapping("/id/{id}")
  public ResponseEntity<Cart> findById(@PathVariable UUID id) {
    return ResponseEntity.of(cartService.findById(id));
  }
}
