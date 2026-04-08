package com.practice.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.entity.Animal;

public interface AnimalDao extends JpaRepository<Animal, Long> {

}
