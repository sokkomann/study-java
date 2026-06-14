package inheritanceTest;

class Animal{
	String name;
	int age;
	String feed;
	
	public Animal() {;}

	public Animal(String name, int age, String feed) {
		super();	// 부모클래스에서는 있어도 그만 없어도 그만
		this.name = name;
		this.age = age;
		this.feed = feed;
	}
//	메소드 앞에 final 을 붙이면, 자식에서는 재정의할 수 없다.
//	그니까 부모에서 구현한 그대로 사용하라는 뜻임
//	final void walk() {
	void walk() {
		System.out.println("걷기");
	}
	void eat() {
		System.out.println("먹기");
	}
	void run() {
		System.out.println("뛰기");
	}
}

class Lion extends Animal {
	int group;		// 플러스알파

	public Lion(String name, int age, String feed, int group) {
		super(name, age, feed);
		this.group = group;		// 플러스알파로 만든거니 초기화
	}
	
	@Override
	void walk() {
		System.out.print("네 발로 ");
		super.walk();
	}
//	void walk() {							// walk메소드를 받는게 맘에 안들어. 나는 다르게 할래 -> 같은이름으로 재정의
//		System.out.println("네발로 걷기");		// 이름이 같아도 더 가까운걸 사용하기 때문에 문제x
//	}
	
	void hunt() {
		System.out.println("사냥하기");
	}
}

public class InheritanceTest02 {
	public static void main(String[] args) {
		Lion 심바 = new Lion("심바",5,"염소",3);
		심바.walk();
		심바.eat();
		심바.run();
		심바.hunt();
	}
}
