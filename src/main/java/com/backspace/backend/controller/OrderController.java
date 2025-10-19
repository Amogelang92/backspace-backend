package com.backspace.backend.controller;

import com.backspace.backend.model.Customer;
import com.backspace.backend.model.Order;
import com.backspace.backend.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @GetMapping("/getAllOrders")
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @PostMapping("/createOrder")
    public Order createOrder(@RequestBody Order order) {

        String datePart = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        int randomPart = new Random().nextInt(9000) + 1000;
        String reference = datePart + "-" + randomPart;

        order.setOrderReferenceNumber(reference);
        return orderRepository.save(order);
    }

    @GetMapping("/getOrdersByCustomer/{id}")
    public List<Order> getOrdersByCustomer(@PathVariable Long id) {
        return orderRepository.findByCustomerId(id);
    }

    @PutMapping("/updateOrder/{id}")
    public ResponseEntity<Order> updateOrder(@PathVariable Long id, @RequestBody Order updatedOrder) {
        return orderRepository.findById(id)
                .map(order -> {
                    order.setQuantity(updatedOrder.getQuantity());
                    return ResponseEntity.ok(orderRepository.save(order));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        orderRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
