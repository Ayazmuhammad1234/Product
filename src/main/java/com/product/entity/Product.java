package com.product.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    private String productName;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    private Set<ProductShop> productShops = new HashSet<>();

	public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Set<ProductShop> getProductShops() {
		return productShops;
	}

	public void setProductShops(Set<ProductShop> productShops) {
		this.productShops = productShops;
	}

	public Product(Long productId, String productName, Set<ProductShop> productShops) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.productShops = productShops;
	}

	public Product() {
		super();
	}

    // Getters and Setters
}

