package com.practice.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.entity.Category;

public interface CategoryDao extends JpaRepository<Category, Long> {

}
