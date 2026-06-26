package com.cmcorner.helloap.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cmcorner.helloap.entity.FoodItems;

public interface FoodItemRepository extends JpaRepository<FoodItems, Long> {
    
}
