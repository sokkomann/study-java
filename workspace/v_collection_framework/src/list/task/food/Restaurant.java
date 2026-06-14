package list.task.food;

import java.util.ArrayList;

import list.task.DBConnecter;

public class Restaurant {

//	- 음식 추가
	public void addFood(Food food) {
//	Food타입 food를 매개변수로 받아 저장소에 저장함.
		DBConnecter.foods.add(new Food(food));
	}

//	- 음식 이름으로 음식 종류 조회
//	문자열 name을 매개변수로 받고 타입을 찾아보자
	public String findTypeByName(String name) {
//	저장소의 길이만큼 반복문 실행
		for(Food food : DBConnecter.foods) {
//	DBConnecter.foods.get(i) 가 한 객체임. 각각의 객체와 받아온 매개변수를 비교함.
//	내가 찾으려는 음식이 저장소에 있어? 그 음식의 타입좀 알려줘
			if(food.getName().equals(name)) {
				return food.getType();
			}
		}
		return null;
//		DBConnecter.foods.stream().filter()
	}
	

//	- 사용자가 원하는 종류의 음식 전체 조회
//	문자열 타입을 매개변수로 받고 저장소 자료형을 리턴하는 메소드
	public ArrayList<Food> findAllByType(String type) {
		ArrayList<Food> foods = new ArrayList<Food>();

		for (int i = 0; i < DBConnecter.foods.size(); i++) {
			if (DBConnecter.foods.get(i).getType().equals(type)) {
				foods.add(DBConnecter.foods.get(i));
			}
		}
		return foods;
	}
//	public void findAllByType(String type) {
//		ArrayList<Food> food = new ArrayList<Food>();
//		for (int i = 0; i < DBConnecter.foods.size(); i++) {
//			if(DBConnecter.foods.get(i).getType().equals(type)) {
//				System.out.println(DBConnecter.foods.get(i).getName());
//			}
//			
//		}
//	}
//	- 음식 종류 수정 후 가격 10% 상승 
//  지금 여기있는건 수정이 완료된 푸드임
	public void updateFood(Food food) {
//	Food타입 객체화 되어있는 매개변수 -> 음식을 수정해야 하니까 음식을 받는거지
//	그니까 음식 가격을 set한다. get한 가격의 1.1배만큼.
		food.setPrice((int)(food.getPrice() * 1.1));
		for (int i = 0; i < DBConnecter.foods.size(); i++) {
//	DBConnecter.foods.get(i) 가 한 객체임. 매개변수 음식의 이름과 저장소의 각 객체의 이름을 비교
//	저장소에 내가 찾는 음식(객체화된 매개변수)의 이름이 같은게(고유,중복x)있으면 그 음식 재설정해줘.
			if(DBConnecter.foods.get(i).getName().equals(food.getName()))
				DBConnecter.foods.set(i, new Food(food));
		}
	}

//	- 사용자가 원하는 종류의 음식 개수 조회
//	문자열 타입을 매개변수로 받고 정수형 개수를 리턴
	public int foodCountByType(String type) {
//	개수를 세기 위한 변수
		int count = 0;
		for (int i = 0; i < DBConnecter.foods.size(); i++) {
//	DBConnecter.foods.get(i) 가 객체임. 각 객체의 타입을 가져와서 매개변수의 타입과 비교
// --> 내가 궁금한 타입의 		
			if (DBConnecter.foods.get(i).getType().equals(type)) {
				count++;
			}
		}
		return count;
	}
}
