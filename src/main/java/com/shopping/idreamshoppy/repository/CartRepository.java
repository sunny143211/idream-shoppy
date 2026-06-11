package com.shopping.idreamshoppy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shopping.idreamshoppy.model.Cart;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Cart findByUserId(Long userId);
}
