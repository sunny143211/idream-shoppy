package com.shopping.idreamshoppy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shopping.idreamshoppy.model.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    void deleteAllByCartId(Long id);
}
