package com.codewithme.www.Repositorys;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codewithme.www.entity.Category;

@Repository
public interface CategortRepository extends JpaRepository<Category,Integer>{

}
