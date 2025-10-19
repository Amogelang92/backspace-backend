package com.backspace.backend.repository;

import com.backspace.backend.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query(value = "Select * from orders where CUSTOMER_ID = ?1", nativeQuery = true)
    List<Order> findByCustomerId(Long customerId);
}
