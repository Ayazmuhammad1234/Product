package com.product.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.product.dto.ProductShopDTO;
import com.product.entity.Product;
import com.product.entity.ProductShop;
import com.product.entity.ProductShopId;
import com.product.entity.Shop;
import com.product.repository.ProductRepo;
import com.product.repository.ProductShopRepository;
import com.product.repository.ShopRepository;

@Service
public class ProductShopService {

    @Autowired
    private ProductRepo productRepository;

    @Autowired
    private ShopRepository shopRepository;

    @Autowired
    private ProductShopRepository productShopRepository;

    public ProductShop addOrUpdate(ProductShopDTO dto) {
        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Shop shop = shopRepository.findById(dto.getShopId())
                .orElseThrow(() -> new RuntimeException("Shop not found"));

        ProductShopId id = new ProductShopId(dto.getProductId(), dto.getShopId());

        // Check if already exists
        ProductShop productShop = productShopRepository.findById(id).orElse(
                new ProductShop(product, shop, dto.getPrice(), dto.getQuantity())
        );

        // Set fields (helpful when updating)
        productShop.setProduct(product);
        productShop.setShop(shop);
        productShop.setPrice(dto.getPrice());
        productShop.setQuantity(dto.getQuantity());
        productShop.setId(id);  // required!

        return productShopRepository.save(productShop);
    }


    public List<ProductShop> getAll() {
        return productShopRepository.findAll();
    }

    public ProductShop getOne(Long productId, Long shopId) {
        return productShopRepository.findById(new ProductShopId(productId, shopId))
                .orElseThrow(() -> new RuntimeException("Not found"));
    }

    public void delete(Long productId, Long shopId) {
        productShopRepository.deleteById(new ProductShopId(productId, shopId));
    }
}
