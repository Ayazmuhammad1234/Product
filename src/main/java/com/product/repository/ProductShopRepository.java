package com.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.product.entity.ProductShop;
import com.product.entity.ProductShopId;

public interface ProductShopRepository extends JpaRepository<ProductShop, ProductShopId> {
}
