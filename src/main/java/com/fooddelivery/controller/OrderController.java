package com.fooddelivery.controller;

import com.fooddelivery.entity.Order;
import com.fooddelivery.entity.OrderStatus;
import com.fooddelivery.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // PLACE ORDER: POST http://localhost:8080/api/orders?userId=1&restaurantId=1
    @PostMapping
    public ResponseEntity<Order> placeOrder(
            @RequestParam Long userId,
            @RequestParam Long restaurantId,
            @RequestBody Order orderRequest) {
        Order saved = orderService.placeOrder(userId, restaurantId, orderRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // READ ALL: GET http://localhost:8080/api/orders
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    // READ ONE: GET http://localhost:8080/api/orders/1
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    // BY USER: GET http://localhost:8080/api/orders/user/1
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Order>> getOrdersByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(orderService.getOrdersByUser(userId));
    }

    // BY RESTAURANT: GET http://localhost:8080/api/orders/restaurant/1
    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<Order>> getOrdersByRestaurant(@PathVariable Long restaurantId) {
        return ResponseEntity.ok(orderService.getOrdersByRestaurant(restaurantId));
    }

    // UPDATE STATUS: PATCH http://localhost:8080/api/orders/1/status?status=CONFIRMED
    @PatchMapping("/{id}/status")
    public ResponseEntity<Order> updateOrderStatus(
            @PathVariable Long id,
            @RequestParam OrderStatus status) {
        return ResponseEntity.ok(orderService.updateOrderStatus(id, status));
    }
}