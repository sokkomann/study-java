package list.task.store;

import java.util.ArrayList;
import java.util.Iterator;

import list.task.DBConnecter;

public class Store {
//	1.제품추가
	public void add(Electronic electronic) {
		DBConnecter.electronics.add(new Electronic(electronic));
	}
//	2.제품명으로 가격조회
	public void findByName(String name) {
		for (int i = 0; i < DBConnecter.electronics.size(); i++) {
			if(DBConnecter.electronics.get(i).getName().equals(name)) {
				System.out.println("찾으시는 상품의 가격은: "+DBConnecter.electronics.get(i).getPrice());
			}
		}
	}
//	3.원하는 브랜드의 제품 전체 조회
	public ArrayList<Electronic> findByBrand(String brand) {
		ArrayList<Electronic> electronics = new ArrayList<Electronic>();	// 빈 리스트생성 - 여기 타입이 맞는 리스트를 담을거임
		for (int i = 0; i < DBConnecter.electronics.size(); i++) {
			if(DBConnecter.electronics.get(i).getBrand().equals(brand)) {
				electronics.add(DBConnecter.electronics.get(i));
			}
				
		}return electronics;
	}
//	4.모든 제품의 평균 가격보다 낮은 제품만 조회
	public ArrayList<Electronic> findLowAverage(){
		int total = 0;
		double average = 0;
		ArrayList<Electronic> electronics = new ArrayList<Electronic>();
		for (int i = 0; i < DBConnecter.electronics.size(); i++) {
			total += DBConnecter.electronics.get(i).getPrice();
		}
		average = total / (double)DBConnecter.electronics.size();
		for (Electronic electronic : DBConnecter.electronics) {
			if(average > electronic.getPrice()) {
				electronics.add(electronic);
			}
		}return electronics;
	}
//	5.카테고리 변경 후, 가격 5% 증가
	public void changeCategory(Electronic electronic) {
		electronic.setPrice((double)electronic.getPrice() * 1.05); 
		for (int i = 0; i < DBConnecter.electronics.size(); i++) {
			if(DBConnecter.electronics.get(i).getName().equals(electronic.getName())) {
				DBConnecter.electronics.set(i, new Electronic(electronic));
			}
		}
	}
}
