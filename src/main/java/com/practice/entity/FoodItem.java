package com.practice.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class FoodItem extends IdClass {
	
	private String name;
	private int qty;
	
	@ManyToOne(cascade = CascadeType.PERSIST)
	private Supplier supplier;
	
	@ManyToMany(mappedBy = "foodItems")
	private List<Animal> animals = new ArrayList<>();
	
	public FoodItem(String name, int qty) {
		super();
		this.name = name;
		this.qty = qty;
	}

}
