package com.codewithme.www.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codewithme.www.Repositorys.ProductRepository;
import com.codewithme.www.entity.Product;

@Service
public class productService {
	@Autowired
	private ProductRepository prepository;
	public void addproduct(Product p) {
		prepository.save(p);
	}
	public List<Product> getAll(){
		return prepository.findAll();
	}
	public void deleteById(int id) {
		prepository.deleteById(id);
	}
	public Optional<Product> fetchbyId(int id) {
		return prepository.findById(id);
	}
	public List<Product> getproByCatId(int id) {
		return prepository.findAllByCategory_Id(id);
	}

}
