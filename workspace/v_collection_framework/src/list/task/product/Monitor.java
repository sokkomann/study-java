package list.task.product;

import list.task.DBConnecter;

public class Monitor {
	public static void main(String[] args) {
		ProductService productService = new ProductService();
		
		Product product1 = new Product(322, "목살", 29000, 10);
		Product product2 = new Product(156, "키친타올", 20900, 20);
		Product product3 = new Product(38, "햇반", 2200, 60);
		Product product4 = new Product(54, "포카칩", 1800, 6);
		Product product5 = new Product(187, "샴푸", 15000, 4);
		Product product6 = new Product(41, "견과류믹스", 9900, 10);
		
		productService.addProduct(product1);
		productService.addProduct(product2);
		productService.addProduct(product3);
		productService.addProduct(product4);
		productService.addProduct(product5);
		productService.addProduct(product6);
		
//		System.out.println(DBConnecter.products);
		
		Product updated3 = new Product(38,"햇반",1980,58);
		productService.updateProduct(updated3);
		System.out.println(productService.findProduct(38));
		
		productService.removeProduct(322);
		System.out.println(productService.findProduct(156));
		System.out.println(productService.findAll());
	}
}
