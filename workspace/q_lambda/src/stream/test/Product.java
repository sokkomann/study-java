package stream.test;

import java.util.Objects;

public class Product {
	private String productName;
	private int price;
	private int stock;
	
	public Product() {;}

	public Product(String productName, int price, int stock) {
		super();
		this.productName = productName;
		this.price = price;
		this.stock = stock;
	}
	
	public int getTotal() {
		return price * stock;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	@Override
	public String toString() {
		return "Product [productName=" + productName + ", price=" + price + ", stock=" + stock + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Product other = (Product) obj;
		return Objects.equals(productName, other.productName);
	}
}
