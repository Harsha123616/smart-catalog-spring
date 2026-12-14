package com.codewithme.www.Repositorys;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codewithme.www.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer> {

	List<Product> findAllByCategory_Id(int id);

}
