package classTest;
//동물 클래스 선언
//
//변수
//이름, 나이, 체력, 먹이 개수, 먹이 종류
//
//메소드
//먹기, 산책하기
//
//먹기
//체력 1증가, 먹이 개수1 감소
//
//산책
//체력 1감소

class Pet{
	String name;
	int age;
	int stamina;
	int countFeed;
	String nameFeed;
	
	public Pet() {;}

	public Pet(String name, int age, int stamina, int countFeed, String nameFeed) {
		this.name = name;
		this.age = age;
		this.stamina = stamina;
		this.countFeed = countFeed;
		this.nameFeed = nameFeed;
	}		// alt + shift + s -> o -> 엔터
	void eat() {
		stamina++;
		countFeed--;
	}
	void walk() {
		stamina--;
	}
	void showState() {
		System.out.println("===현재스탯===");
		System.out.println("이름 "+name);
		System.out.println("나이: " +age);
		System.out.println("체력: " +stamina);
		System.out.println("먹이 종류: " +nameFeed);
		System.out.println("먹이 개수: " +countFeed);
		System.out.println("===========");
	}
	
}
public class ClassTask03 {
	public static void main(String[] args) {
		Pet animal = new Pet("망고", 5, 90, 2, "고기");
		animal.showState();
		animal.eat();
	}
}
