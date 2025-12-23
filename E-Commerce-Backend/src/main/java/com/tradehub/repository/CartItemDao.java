package com.tradehub.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tradehub.models.CartItem;

public interface CartItemDao extends JpaRepository<CartItem, Integer>{

}

