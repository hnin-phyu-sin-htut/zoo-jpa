package com.practice.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Supplier extends IdClass {
	
	private String supplierName;
	private String contactNumber;
	private String address;
	
	@OneToMany(mappedBy = "supplier")
	private List<FoodItem> foodItems = new ArrayList<>();
	
	public void addFoodItem(FoodItem foodItem) {
		foodItem.setSupplier(this);
		foodItems.add(foodItem);
	}
	
	public Supplier(String supplierName, String contactNumber, String address) {
		super();
		this.supplierName = supplierName;
		this.contactNumber = contactNumber;
		this.address = address;
	}

}
