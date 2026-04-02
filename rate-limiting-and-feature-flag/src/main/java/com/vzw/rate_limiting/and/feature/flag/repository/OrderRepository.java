package com.vzw.rate_limiting.and.feature.flag.repository;

import com.vzw.rate_limiting.and.feature.flag.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
}