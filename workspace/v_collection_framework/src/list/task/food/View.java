package list.task.food;

import list.task.DBConnecter;

public class View {
	public static void main(String[] args) {
//		레스토랑 클래스 restaurant 으로 객체화 객체명 restaurant
		Restaurant restaurant = new Restaurant(); 
//		food(n)을 객체명으로 두고 각각 객체화 -> 푸드 생성
		Food food1 = new Food("제육볶음", 12000, "한식");
		Food food2 = new Food("로제 떡볶이", 14000, "한식");
		Food food3 = new Food("스시", 24000,"일식");
		Food food4 = new Food("라멘", 12000,"일식");
		Food food5 = new Food("파스타", 14000,"양식");
		Food food6 = new Food("참치김밥", 5000,"한식");
		Food food7 = new Food("스테이크", 59000,"양식");
//		객체명 restaurant 으로 addFood 메소드에 접근해서 ArrayList에 food(n)을 추가
		restaurant.addFood(food1);
		restaurant.addFood(food2);
		restaurant.addFood(food3);
		restaurant.addFood(food4);
		restaurant.addFood(food5);
		restaurant.addFood(food6);
		restaurant.addFood(food7);
		
//		for (int i = 0; i < DBConnecter.foods.size(); i++) {
//			System.out.println(DBConnecter.foods.get(i));
//		}
//		restaurant.findTypeByName("제육볶음")가 값임
		System.out.println(restaurant.findTypeByName("제육볶음"));
		System.out.println(restaurant.findTypeByName("탕수육"));
		
		restaurant.updateFood(food2);
		
		System.out.println(restaurant.foodCountByType("한식")+"개");

	}
}
