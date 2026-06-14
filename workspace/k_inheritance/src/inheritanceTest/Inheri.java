package inheritanceTest;

class Animals {
	String name;
	int monthAge;
	String feed;
	
	public Animals() {;}

	public Animals(String name, int monthAge, String feed) {
		super();
		this.name = name;
		this.monthAge = monthAge;
		this.feed = feed;
	}
	void walk() {
		System.out.println("걷는다");
	}
	void eat() {
		System.out.println("먹는다");
	}
	void run() {
		System.out.println("뛴다");
	}
}

class Tiger extends Animals{
	int group;
	
	public Tiger() {;}

	public Tiger(String name, int monthAge, String feed, int group) {
		super(name, monthAge, feed);
		this.group = group;
	}
	@Override
	void walk() {
		// TODO Auto-generated method stub
		System.out.print("네 발로");
		super.walk();
	}
	void hunt() {
		System.out.println("사냥을 한다");
	}
	
}
public class Inheri {
	public static void main(String[] args) {
		Animals ani = new Animals();
		System.out.println(ani.feed);
		Tiger 호돌이 = new Tiger("호돌이", 24, "닭",2);
		System.out.println(호돌이.feed);
		호돌이.eat();
		호돌이.run();
		호돌이.walk();
	}
}
