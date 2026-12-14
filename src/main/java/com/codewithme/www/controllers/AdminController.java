package com.codewithme.www.controllers;

import java.io.IOException;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.codewithme.www.dto.productDt;
import com.codewithme.www.entity.Category;
import com.codewithme.www.entity.Product;
import com.codewithme.www.services.Categoryservice;
import com.codewithme.www.services.productService;

import jakarta.persistence.criteria.Path;
import java.io.IOException;
import java.nio.file.Files;

import java.nio.file.Paths;

@Controller
public class AdminController {
	@Autowired
	private Categoryservice service;

	@Autowired
	private productService pservice;

	public static String uploDir = System.getProperty("user.dir") + "/src/main/resources/static/productimages";

	@GetMapping("/page")
	public String home() {
	    return "index";
	}

	@GetMapping("/admin")
	public String admin() {
	    return "admin";
	}

	@GetMapping("/admin/categories")
	public String get(Model model) {
	    List<Category> l = service.get();
	    model.addAttribute("categories", l);
	    return "categories";
	}

	@GetMapping("/admin/categories/add")
	public String add(Model model) {
	    Category c = new Category();
	    model.addAttribute("category", c);
	    return "categoriesAdd";
	}

	@PostMapping("/admin/categories/add")
	public String add(@ModelAttribute("category") Category category) {
	    service.add(category);
	    return "redirect:/admin/categories";
	}

	@GetMapping("/admin/categories/delete/{id}")
	public String deletebyid(@PathVariable("id") int id) {
	    service.deletebyid(id);
	    return "redirect:/admin/categories";
	}

	@GetMapping("/admin/categories/update/{id}")
	public String update(@PathVariable("id") int id, Model model) {
	    Optional<Category> category = service.fetchbyid(id);
	    if (category.isPresent()) {
	        model.addAttribute("category", category.get());
	        return "categoriesAdd";
	    } else {
	        return "error";
	    }
	}

	@GetMapping("/admin/products")
	public String Productpage(Model model) {
	    List<Product> l = pservice.getAll();
	    model.addAttribute("products", l);
	    return "products";
	}

	@GetMapping("/admin/products/add")
	public String Addproduct(Model model) {
	    productDt p = new productDt();
	    model.addAttribute("productDTO", p);
	    model.addAttribute("categories", service.get());
	    return "productAdd";
	}

	@PostMapping("/admin/products/add")
	public String Add(@ModelAttribute("productDTO") productDt p,
	                  @RequestParam("productImage") MultipartFile file,
	                  @RequestParam("imgName") String imgName) throws IOException {
	    Product pro = new Product();
	    pro.setId(p.getId());
	    pro.setName(p.getName());
	    pro.setPrice(p.getPrice());
	    pro.setDescription(p.getDescription());
	    pro.setWeight(p.getWeight());
	    pro.setCategory(service.fetchbyid(p.getCategoryId()).get());
	    String imageUUID;
	    if (!file.isEmpty()) {
	        imageUUID = file.getOriginalFilename();
	        java.nio.file.Path path = Paths.get(uploDir, imageUUID);
	        Files.write(path, file.getBytes());
	    } else {
	        imageUUID = imgName;
	    }
	    pro.setImageName(imageUUID);
	    pservice.addproduct(pro);
	    return "redirect:/admin/products";
	}
	
     @GetMapping("/admin/product/delete/{id}")
     public String delete(@PathVariable("id")int id) {
    	 pservice.deleteById(id);
    	 return "redirect:/admin/products";
     }
     @GetMapping("/admin/product/update/{id}")
     public String updates(@PathVariable("id")int id, Model model) {
    	 Product pro = pservice.fetchbyId(id).get();
    	 productDt t = new productDt();
    	 t.setId(pro.getId());
    	 t.setName(pro.getName());
    	 t.setPrice(pro.getPrice());
    	 t.setWeight(pro.getWeight());
    	 t.setDescription(pro.getDescription());
    	 t.setCategoryId(pro.getCategory().getId());
    	 t.setImageName(pro.getImageName());
    	 model.addAttribute("categories",service.get());
    	 model.addAttribute("productDTO",t);
    	 return "productAdd";
     }
     @GetMapping("/home")
     public String logout() {
     	  return "index";
     }
 
  }





