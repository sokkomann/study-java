package list.test;

import java.util.ArrayList;
import java.util.Objects;

class Product{
	String name;
	int price;
	
	public Product() {;}

	public Product(String name, int price) {
		super();
		this.name = name;
		this.price = price;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Product [name=" + name + ", price=" + price + "]";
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
		return Objects.equals(name, other.name);
	}
	
	public void printInfo() {
		System.out.println("상품: "+this.name+" 가격: "+this.price);
	}
	
	public void productRise(int amount) {
		this.price += amount;
	}
	
	public void productDiscount(int amount) {
		this.price -= amount;
	}
	
}

public class ArrayListTest04 {
	
	public static void updateProducts(ArrayList<Product> data, int amount, int firstIndex, int secondIndex) {
		data.get(firstIndex).price += amount;
		data.remove(secondIndex);
	}
	
	public static void main(String[] args) {
		ArrayList<Product> products = new ArrayList<Product>();
		
		products.add(new Product("햇반",1500));
		products.add(new Product("샴푸", 12000));
		products.add(new Product("비누", 3000));
		
		for (int i = 0; i < products.size(); i++) {
			System.out.println(products.get(i));
			products.get(i).printInfo();
		}

		//		Product secondProduct = products.get(1);
//		secondProduct.price += 500;
		
//		products.remove(0);
		
//		System.out.println("=========수정 후=========");
//		for (int i = 0; i < products.size(); i++) {
//			products.get(i).printInfo();
//		}
		
//		products.get(1).productRise(500);
//		products.remove(0);
		
//		System.out.println("=========수정 후=========");
//		for (int i = 0; i < products.size(); i++) {
//			products.get(i).printInfo();
//		}
//		
		updateProducts(products,500,1,0);
		
		System.out.println("=========수정 후=========");
		for (int i = 0; i < products.size(); i++) {
			products.get(i).printInfo();
		}
	}
}


