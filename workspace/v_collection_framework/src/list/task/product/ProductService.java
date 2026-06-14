package list.task.product;

import java.util.ArrayList;
import java.util.List;

import list.task.DBConnecter;

public class ProductService {
//	- 상품 추가
	public void addProduct(Product product) {
		DBConnecter.products.add(new Product(product));
	}
//	- 상품 수정
	public void updateProduct(Product product) {
		for (int i = 0; i < DBConnecter.products.size(); i++) {
			if(product.getId() == DBConnecter.products.get(i).getId()) {
				DBConnecter.products.set(i, new Product(product));
			}
		}
	}
//	- 상품 삭제
	public void removeProduct(int id) {
		for (int i = 0; i < DBConnecter.products.size(); i++) {
			if(DBConnecter.products.get(i).getId() == id) {
				System.out.println(DBConnecter.products.get(i).getName()+
						" 을(를) 목록에서 삭제합니다.");
				DBConnecter.products.remove(i);
			}
		}
	}
//	- 상품 조회
	public String findProduct(int id) {
		for (int i = 0; i < DBConnecter.products.size(); i++) {
			if(DBConnecter.products.get(i).getId() == (id)) {
				return "상품번호["+id+"]의 품명은 "+DBConnecter.products.get(i).getName()+
						", 가격은"+DBConnecter.products.get(i).getPrice()+
						", 남은 재고는 "+DBConnecter.products.get(i).getStock();
			}
		}
		return "상품의 정보가 없습니다.";
	}
//	- 상품 목록	
	public List<Product> findAll(){
		ArrayList<Product> newProducts = new ArrayList<Product>();
		for (int i = 0; i < DBConnecter.products.size(); i++) {
			newProducts.add(new Product(DBConnecter.products.get(i)));
		}return newProducts;
	}
}
