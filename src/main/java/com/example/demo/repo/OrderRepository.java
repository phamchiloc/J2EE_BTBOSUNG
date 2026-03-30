package com.example.demo.repo;

import com.example.demo.domain.Order;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends MongoRepository<Order, String> {

    // Find orders by customer email
    List<Order> findByCustomerEmailOrderByCreatedAtDesc(String customerEmail);
}
