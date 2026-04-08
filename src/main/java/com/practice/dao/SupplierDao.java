package com.practice.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.entity.Supplier;

public interface SupplierDao extends JpaRepository<Supplier, Long> {

}
