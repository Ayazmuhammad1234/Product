package com.product.entity;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
@Entity
public class Shop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "shop", cascade = CascadeType.ALL)
    private Set<ProductShop> productShops = new HashSet<>();

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Set<ProductShop> getProductShops() {
		return productShops;
	}

	public void setProductShops(Set<ProductShop> productShops) {
		this.productShops = productShops;
	}

	public Shop(Long id, String name, Set<ProductShop> productShops) {
		super();
		this.id = id;
		this.name = name;
		this.productShops = productShops;
	}

	@Override
	public String toString() {
		return "Shop [id=" + id + ", name=" + name + ", productShops=" + productShops + "]";
	}

	public Shop() {
		super();
	}

    // Getters and Setters
    
    
}
