package list.task.store;

import java.util.Objects;
//제품명(name)
//가격(price)
//브랜드(brand)
//카테고리(category)
public class Electronic {
	private String name;
	private double price;
	private String brand;
	private String category;
	
	public Electronic() {;}
	
	public Electronic(Electronic electronic) {
		this(electronic.name, electronic.price, electronic.brand, electronic.category);
	}

	public Electronic(String name, double price, String brand, String category) {
		super();
		this.name = name;
		this.price = price;
		this.brand = brand;
		this.category = category;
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

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	@Override
	public String toString() {
		return "Electronics [name=" + name + ", price=" + price + ", brand=" + brand + ", category=" + category + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Electronic other = (Electronic) obj;
		return Objects.equals(name, other.name);
	}
}
