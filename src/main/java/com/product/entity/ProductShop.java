package com.product.entity;
import jakarta.persistence.*;

@Entity
public class ProductShop {

    @EmbeddedId
    private ProductShopId id = new ProductShopId();

    @ManyToOne
    @MapsId("productId")
    @JoinColumn(name = "product_id")
    private Product product;

    @ManyToOne
    @MapsId("shopId")
    @JoinColumn(name = "shop_id")
    private Shop shop;

    private double price;
    private int quantity;

    // Constructors
    public ProductShop() {}

    public ProductShop(Product product, Shop shop, double price, int quantity) {
        this.product = product;
        this.shop = shop;
        this.price = price;
        this.quantity = quantity;
        this.id = new ProductShopId(product.getProductId(),shop.getId());
    }

	public ProductShopId getId() {
		return id;
	}

	public void setId(ProductShopId id) {
		this.id = id;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public Shop getShop() {
		return shop;
	}

	public void setShop(Shop shop) {
		this.shop = shop;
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

	public ProductShop(ProductShopId id, Product product, Shop shop, double price, int quantity) {
		super();
		this.id = id;
		this.product = product;
		this.shop = shop;
		this.price = price;
		this.quantity = quantity;
	}

	@Override
	public String toString() {
		return "ProductShop [id=" + id + ", product=" + product + ", shop=" + shop + ", price=" + price + ", quantity="
				+ quantity + "]";
	}


    // Getters and Setters
}
