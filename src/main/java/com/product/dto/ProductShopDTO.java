package com.product.dto;
public class ProductShopDTO {
	
	
	
    private Long productId;
    private Long shopId;
    private double price;
    private int quantity;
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
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public ProductShopDTO(Long productId, Long shopId, double price, int quantity) {
		super();
		this.productId = productId;
		this.shopId = shopId;
		this.price = price;
		this.quantity = quantity;
	}
	public ProductShopDTO() {
		super();
	}
	@Override
	public String toString() {
		return "ProductShopDTO [productId=" + productId + ", shopId=" + shopId + ", price=" + price + ", quantity="
				+ quantity + "]";
	}

    // Getters and Setters
}
