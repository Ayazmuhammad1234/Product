package com.product.entity;
import java.io.Serializable;
import java.util.Objects;
import jakarta.persistence.*;

@Embeddable
public class ProductShopId implements Serializable {

    private Long productId;
    private Long shopId;

    // Constructors
    public ProductShopId() {}

    public ProductShopId(Long productId, Long shopId) {
        this.productId = productId;
        this.shopId = shopId;
    }

    // hashCode and equals (required for composite key)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProductShopId)) return false;
        ProductShopId that = (ProductShopId) o;
        return Objects.equals(productId, that.productId) &&
               Objects.equals(shopId, that.shopId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId, shopId);
    }

	public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	public Long getShopId() {
		return shopId;
	}

	public void setShopId(Long shopId) {
		this.shopId = shopId;
	}

    // Getters and Setters
}
