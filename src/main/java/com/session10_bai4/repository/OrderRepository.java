package com.session10_bai4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.session10_bai4.entity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
}
