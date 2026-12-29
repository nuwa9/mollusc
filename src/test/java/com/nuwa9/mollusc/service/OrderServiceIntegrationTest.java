package com.nuwa9.mollusc.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.nuwa9.mollusc.model.Order;
import com.nuwa9.mollusc.model.OrderStatus;
import jakarta.transaction.Transactional;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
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
public class OrderServiceIntegrationTest {

  @Autowired private OrderService orderService;

  private Order order;

  private static final OffsetDateTime CREATED_FIRST =
      OffsetDateTime.parse("2025-08-14T15:42:10+02:00");
  private static final OffsetDateTime CREATED_SECOND =
      OffsetDateTime.parse("2026-08-14T15:42:10+02:00");
  private static final OffsetDateTime CREATED_FROM =
      OffsetDateTime.parse("2024-08-14T15:42:10+02:00");
  private static final OffsetDateTime CREATED_TO = OffsetDateTime.now();

  @BeforeEach
  void beforeEach() {
    order = new Order();

    order.setCreatedAt(CREATED_FIRST);
    order.setStatus(OrderStatus.PENDING);
    order.setTotalAmount(BigDecimal.valueOf(ThreadLocalRandom.current().nextDouble(1, 10)));
    order.setUserId(UUID.randomUUID());
  }

  @Test
  void findAllOrders_shouldReturnOrders() {
    Order otherOrder = new Order();

    otherOrder.setCreatedAt(OffsetDateTime.MAX);
    otherOrder.setStatus(OrderStatus.CANCELLED);
    otherOrder.setTotalAmount(BigDecimal.valueOf(ThreadLocalRandom.current().nextDouble(1, 10)));
    otherOrder.setUserId(UUID.randomUUID());

    orderService.saveOrder(order);
    orderService.saveOrder(otherOrder);

    List<Order> fetchedOrders = orderService.findAll();
    assertThat(fetchedOrders.size()).isEqualTo(2);
  }

  @Test
  void findOrderById_shouldReturnOrder() {
    UUID uuid = orderService.saveOrder(order).getId();
    Optional<Order> fetchedOrder = orderService.findById(uuid);

    fetchedOrder.ifPresent(presentOrder -> {
      assertThat(presentOrder.getId()).isEqualTo(order.getId());
      assertThat(presentOrder.getCreatedAt()).isEqualTo(order.getCreatedAt());
      assertThat(presentOrder.getStatus()).isEqualTo(order.getStatus());
      assertThat(presentOrder.getTotalAmount()).isEqualTo(order.getTotalAmount());
    });
  }

  @Test
  void findOrderByUserId_shouldReturnOrder() {
    Order savedOrder = orderService.saveOrder(order);
    Order fetchedOrder = orderService.findByUserId(order.getUserId()).getFirst();

    assertThat(fetchedOrder.getId()).isNotNull();
    assertThat(fetchedOrder.getCreatedAt()).isEqualTo(savedOrder.getCreatedAt());
    assertThat(fetchedOrder.getStatus()).isEqualTo(savedOrder.getStatus());
    assertThat(fetchedOrder.getTotalAmount()).isEqualTo(savedOrder.getTotalAmount());
  }

  @Test
  void findOrderByStatus_shouldReturnOrders() {
    Order otherOrder = new Order();

    otherOrder.setCreatedAt(OffsetDateTime.MAX);
    otherOrder.setStatus(OrderStatus.PENDING);
    otherOrder.setTotalAmount(BigDecimal.valueOf(ThreadLocalRandom.current().nextDouble(1, 10)));
    otherOrder.setUserId(UUID.randomUUID());

    orderService.saveOrder(order);
    orderService.saveOrder(otherOrder);

    List<Order> fetchedOrders = orderService.findByStatus(OrderStatus.PENDING);
    assertThat(fetchedOrders.size()).isEqualTo(2);
  }

  @Test
  void findAllOrdersByCreatedAtBetween_shouldReturnOrders() {
    Order otherOrder = new Order();

    otherOrder.setCreatedAt(CREATED_SECOND);
    otherOrder.setStatus(OrderStatus.PENDING);
    otherOrder.setTotalAmount(BigDecimal.valueOf(ThreadLocalRandom.current().nextDouble(1, 10)));
    otherOrder.setUserId(UUID.randomUUID());

    orderService.saveOrder(order);
    orderService.saveOrder(otherOrder);

    List<Order> historicalOrders = orderService.findAllByCreatedAtBetween(CREATED_FROM, CREATED_TO);
    Order firstOrder = historicalOrders.getFirst();
    Order secondOrder = historicalOrders.getLast();

    assertThat(firstOrder.getId()).isNotNull();
    assertThat(historicalOrders.size()).isEqualTo(2);
    assertTrue(firstOrder.getCreatedAt().isBefore(secondOrder.getCreatedAt()));
  }
}
