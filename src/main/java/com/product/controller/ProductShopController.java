package com.product.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.product.dto.ProductShopDTO;
import com.product.entity.ProductShop;
import com.product.service.ProductShopService;

@RestController
@RequestMapping("/api/product-shops")
public class ProductShopController {

    @Autowired
    private ProductShopService productShopService;

    @PostMapping
    public ResponseEntity<ProductShop> add(@RequestBody ProductShopDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productShopService.addOrUpdate(dto));
    }

    @GetMapping
    public List<ProductShop> getAll() {
        return productShopService.getAll();
    }

    @GetMapping("/{productId}/{shopId}")
    public ProductShop getOne(@PathVariable Long productId, @PathVariable Long shopId) {
        return productShopService.getOne(productId, shopId);
    }

    @DeleteMapping("/{productId}/{shopId}")
    public ResponseEntity<Void> delete(@PathVariable Long productId, @PathVariable Long shopId) {
        productShopService.delete(productId, shopId);
        return ResponseEntity.noContent().build();
    }
}
