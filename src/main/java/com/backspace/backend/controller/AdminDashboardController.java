package com.backspace.backend.controller;

import com.backspace.backend.model.Order;
import com.backspace.backend.repository.CustomerRepository;
import com.backspace.backend.repository.OrderRepository;
import com.backspace.backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/admin-dash")
public class AdminDashboardController {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    @GetMapping("/counts")
    public Map<String, Long> getCounts() {
        Map<String, Long> counts = new HashMap<>();
        counts.put("customers", customerRepository.count());
        counts.put("products", productRepository.count());
        counts.put("orders", orderRepository.count());
        return counts;
    }
}
