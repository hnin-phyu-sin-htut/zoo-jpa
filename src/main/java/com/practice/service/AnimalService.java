package com.practice.service;

import org.springframework.stereotype.Service;

import com.practice.dao.AnimalDao;
import com.practice.dao.CategoryDao;
import com.practice.entity.Animal;
import com.practice.entity.Cage;
import com.practice.entity.Category;
import com.practice.entity.FoodItem;
import com.practice.entity.Supplier;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AnimalService {
	
	private final CategoryDao categoryDao;
	
	@Transactional
	public void createDB() {
		Animal a1 = new Animal("Tiger", 15);
		Animal a2 = new Animal("Horse", 20);
		
		Cage cg1 = new Cage("001", "North");
		Cage cg2 = new Cage("002", "East");
		Cage cg3 = new Cage("003", "South");
		Cage cg4 = new Cage("004", "West");
		
		Category c1 = new Category("Carnibal");
		Category c2 = new Category("Mammal");
		
		FoodItem food1 = new FoodItem("Meat", 20);
		FoodItem food2 = new FoodItem("Vegetables", 20);
		
		Supplier s1 = new Supplier("Mg Mg", "333-333-333", "Yangon");
		Supplier s2 = new Supplier("Ag Ag", "123-456-789", "Mandalay");
		
		a1.addCage(cg1);
		a1.addCage(cg2);
		a2.addCage(cg3);
		a2.addCage(cg4);
		
		s1.addFoodItem(food1);
		s2.addFoodItem(food2);
		
		a1.addFoodItem(food1);
		a2.addFoodItem(food2);
		
		c1.addAnimal(a1);
		c2.addAnimal(a2);
		
		categoryDao.save(c1);
		categoryDao.save(c2);
	}

}
