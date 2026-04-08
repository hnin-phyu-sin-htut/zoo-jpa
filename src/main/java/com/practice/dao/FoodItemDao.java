package com.practice.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.entity.FoodItem;

public interface FoodItemDao extends JpaRepository<FoodItem, Long> {

}
