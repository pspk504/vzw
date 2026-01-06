package com.vzw.cart_service.repository;

import com.vzw.cart_service.domain.Cart;
import com.vzw.cart_service.domain.enums.CartStatus;
import org.springframework.data.jpa.repository.JpaRepository;



import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUserEmailAndStatus(String userEmail, CartStatus status);


}

