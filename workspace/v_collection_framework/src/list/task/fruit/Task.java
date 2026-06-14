package list.task.fruit;

import java.util.ArrayList;

import list.task.DBConnecter;
//static이니까 DBConnecter(클래스명)로 바로접근 ArrayList의 프루츠 요소들이 담겨있는걸 출력
//Task(Main) → Market 기능 호출 → Market 이 DBConnecter.fruits 사용 → Fruit 데이터 보관
public class Task {
	public static void main(String[] args) {
		Market market = new Market(); // 마켓클래스 호출. 객체화
		
		Fruit fruit = new Fruit(); // 프룻클래스 호출. fruit 2개 만듦(객체화)
		Fruit fruit2 = new Fruit();
		
		fruit.setName("사과"); // 프룻1 이름set
		fruit.setPrice(3000); // 프룻1 가격set
		
		fruit2.setName("배"); // 프룻2 이름set
		fruit2.setPrice(1500); // 프룻2 가격set
		Fruit fruit3 = new Fruit("복숭아", 30000);
		Fruit fruit4 = new Fruit("수박", 40000);
		
		market.add(fruit); // 마켓의 add메소드 실행위해 객체화된 마켓으로 접근하고
		market.add(fruit2); // add메소드 실행. 매개변수는 프룻1 or 프룻2
		market.add(fruit3);
		market.add(fruit4);
		
//		System.out.println(DBConnecter.fruits);
		System.out.println(market.findAll());
		market.delete("수박");
		System.out.println(market.findPriceByName("사과"));
		System.out.println(market.checkPrice(30000));
		System.out.println(market.findAll());
		
	}
}