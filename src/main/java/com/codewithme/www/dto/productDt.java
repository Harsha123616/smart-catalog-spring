package com.codewithme.www.dto;

import com.codewithme.www.entity.Category;

public class productDt {
    @Override
	public String toString() {
		return "productDt [id=" + id + ", name=" + name + ", price=" + price + ", weight=" + weight + ", description="
				+ description + ", imageName=" + imageName + ", CategoryId=" + CategoryId + "]";
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public double getWeight() {
		return weight;
	}
	public void setWeight(double weight) {
		this.weight = weight;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getImageName() {
		return imageName;
	}
	public void setImageName(String imageName) {
		this.imageName = imageName;
	}
	public int getCategoryId() {
		return CategoryId;
	}
	public void setCategoryId(int category) {
		 CategoryId = category;
	}
	public productDt(int id, String name, double price, double weight, String description, String imageName,
			int categoryId) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.weight = weight;
		this.description = description;
		this.imageName = imageName;
		CategoryId = categoryId;
	}
	public productDt() {
		super();
	}
	private int id;
	private String name;
	private double price;
	private double weight;
	private String description;
	private String imageName;
	private int CategoryId;
}
