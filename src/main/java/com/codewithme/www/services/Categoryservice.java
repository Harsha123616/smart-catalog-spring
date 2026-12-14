package com.codewithme.www.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codewithme.www.Repositorys.CategortRepository;
import com.codewithme.www.entity.Category;

@Service
public class Categoryservice {
	@Autowired
	private CategortRepository category;
	
	public List<Category> get(){
		return category.findAll();
	}
   
	public void add(Category categor) {
		category.save(categor);
	}
	public void deletebyid(int id) {
		category.deleteById(id);
	}
	public Optional<Category> fetchbyid(int id) {
		return category.findById(id);
	}
}
