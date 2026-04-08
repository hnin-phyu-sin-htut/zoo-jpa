package com.practice.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.entity.Cage;

public interface CageDao extends JpaRepository<Cage, Long> {

}
