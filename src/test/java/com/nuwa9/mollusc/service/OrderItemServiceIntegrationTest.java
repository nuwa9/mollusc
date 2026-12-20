package com.nuwa9.mollusc.service;

import com.nuwa9.mollusc.model.OrderItem;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
public class OrderItemServiceIntegrationTest {

    @Autowired
    private OrderItemService orderItemService;

    private OrderItem orderItem;

    @BeforeEach
    void beforeEach() {
        orderItem = new OrderItem();
        orderItem.setOrderId(UUID.randomUUID());
        orderItem.setPriceAtPurchase(BigDecimal.valueOf(ThreadLocalRandom.current().nextDouble(1, 10)));
        orderItem.setProductId(UUID.randomUUID());
        orderItem.setQuantity(ThreadLocalRandom.current().nextInt(1, 10));
    }

    @Test
    void findAllOrderItems_shouldReturnOrderItems() {
        OrderItem otherOrderItem = new OrderItem();
        otherOrderItem.setOrderId(UUID.randomUUID());
        otherOrderItem.setPriceAtPurchase(BigDecimal.valueOf(ThreadLocalRandom.current().nextDouble(1, 10)));
        otherOrderItem.setProductId(UUID.randomUUID());
        otherOrderItem.setQuantity(ThreadLocalRandom.current().nextInt(1, 10));

        orderItemService.saveOrderItem(orderItem);
        orderItemService.saveOrderItem(otherOrderItem);

        List<OrderItem> fetchedOrderItems = orderItemService.findAll();
        assertThat(fetchedOrderItems.size()).isEqualTo(2);
    }

    @Test
    void findOrderItemById_shouldReturnOrderItem() {
        UUID uuid = orderItemService.saveOrderItem(orderItem).getId();
        Optional<OrderItem> fetchedOrderItem = orderItemService.findById(uuid);

        fetchedOrderItem.ifPresent(presentOrderItem -> {
            assertThat(presentOrderItem.getOrderId()).isEqualTo(orderItem.getOrderId());
            assertThat(presentOrderItem.getPriceAtPurchase()).isEqualTo(orderItem.getPriceAtPurchase());
            assertThat(presentOrderItem.getProductId()).isEqualTo(orderItem.getProductId());
            assertThat(presentOrderItem.getQuantity()).isEqualTo(orderItem.getQuantity());
        });
    }

    @Test
    void findOrderItemByOrderId_shouldReturnOrderItem() {
        UUID uuid = orderItemService.saveOrderItem(orderItem).getOrderId();
        OrderItem fetchedOrderItem = orderItemService.findByOrderId(uuid).getFirst();

        assertThat(fetchedOrderItem.getOrderId()).isEqualTo(orderItem.getOrderId());
        assertThat(fetchedOrderItem.getPriceAtPurchase()).isEqualTo(orderItem.getPriceAtPurchase());
        assertThat(fetchedOrderItem.getProductId()).isEqualTo(orderItem.getProductId());
        assertThat(fetchedOrderItem.getQuantity()).isEqualTo(orderItem.getQuantity());
    }

    @Test
    void findOrderItemByProductId_shouldReturnOrderItem() {
        UUID uuid = orderItemService.saveOrderItem(orderItem).getProductId();
        OrderItem fetchedOrderItem = orderItemService.findByProductId(uuid).getFirst();

        assertThat(fetchedOrderItem.getOrderId()).isEqualTo(orderItem.getOrderId());
        assertThat(fetchedOrderItem.getPriceAtPurchase()).isEqualTo(orderItem.getPriceAtPurchase());
        assertThat(fetchedOrderItem.getProductId()).isEqualTo(orderItem.getProductId());
        assertThat(fetchedOrderItem.getQuantity()).isEqualTo(orderItem.getQuantity());
    }
}
