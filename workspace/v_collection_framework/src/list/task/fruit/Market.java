package list.task.fruit;

import java.util.List;

import list.task.DBConnecter;

public class Market {
//	- 과일 추가
// 프룻을 매개변수로 저장소에 추가
	public void add(Fruit fruit) {
		DBConnecter.fruits.add(fruit);
	}

//	- 과일 삭제
//	문자열 이름을 매개변수로 받음
	public void delete(String name) {
//	ArrayList의 길이만큼 반복횟수 실행
		for (int i = 0; i < DBConnecter.fruits.size(); i++) {
//	'DBConnecter.fruits.get(i)'가 한 객체임. 그 객체의 네임을 가져와서(getName메소드)
//	매개변수로 받은 name과 비교해서 같나요? --> 내가 삭제하려는 과일이 있는데 거기 걔 있어?
//	있어-> 삭제 		
			if (DBConnecter.fruits.get(i).getName().equals(name)) {
				DBConnecter.fruits.remove(i);
			}
		}
	}

//	- 과일 가격이 평균 가격보다 낮은 지 검사
//	정수형 price를 매개변수로 받고 과일가격들의 평균을 산출한뒤 비교하자
	public boolean checkPrice(int price) {
//		변수만들고
		int total = 0;
		double average = 0.0;
//	배열길이만큼 반복문 실행. DBConnecter.fruits.get(i) 가 한 객체임.
//	그 객체의 price 가져와서 total에 더함 -> 총 가격합산이 total담기고 average도 계산
		for (int i = 0; i < DBConnecter.fruits.size(); i++) {
			total += DBConnecter.fruits.get(i).getPrice();
		}

		average = (double) total / DBConnecter.fruits.size();
		System.out.println("평균가격은: "+average);
//	매개변수와 평균가격을 비교 입력한 가격이 낮으면 참 아니면 거짓		
		return average > price;

	}

//	- 과일 전체 조회
	public List<Fruit> findAll() { // 리스트는 어레이 리스트의 부모. 혹시나 나중에 자료구조를 변경할 경우 유지보수가 쉬움
		return DBConnecter.fruits;
	}

//	- 과일 이름으로 가격 조회
//	이름으로 가격 조회니까 이름을 매개변수로 받음 DBConnecter.fruits.get(i) 가 한 객체임.
	public int findPriceByName(String fruitName) {
//  내가 입력한 이름의 과일이 거기 있니? 있으면 얼마인지 알려줘
		for (int i = 0; i < DBConnecter.fruits.size(); i++) {
			if (DBConnecter.fruits.get(i).getName().equals(fruitName)) {
				return DBConnecter.fruits.get(i).getPrice();
			}
		}
//		없으면 -1 을 돌려줌. 가격은 음수일 수 없으니 충분히 의미있는 리턴이다.
		return -1;
	}
}