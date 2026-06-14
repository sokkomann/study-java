package inheritanceTest;

class A{
	String name;
	int age;
	
//	public A() {;}	// 이걸 작성해야 16번이 오류해결.
	
	public A() {
		System.out.println("부모생성자 호출됨");
	}
	
	public A(String name, int age) {
		this.name = name;
		this.age = age;
	}
}

class B extends A {		// A를 상속받고
	String gender;	// 이게 +알파된거

	public B() {
		System.out.println("자식생성자 호출됨");
	}
	
	public B(String name, int age, String gender) {
//		this.name = name;
//		this.age = age;
		super(name, age);	// 이게 23,24와 마찬가지
		this.gender = gender;		// alt + shift + s -> o -> 아래방향
}
	
	
}

public class InheritanceTest01 {
	public static void main(String[] args) {
//		B b = new B("홍길동",20,"선택안함");	// B 필드만 생성자로 메모리에 올라간것 같지만 B필드를 호출하면 항상 A필드도
		B b = new B();					// B 필드만 메모리에 올라가는것 같지만, B랑 A랑 같이 메모리에 할당됨
		
		b.age = 20;		
		b.name ="홍길동";
		
		System.out.println(b.age);
		System.out.println(b.name);
		System.out.println(b.gender);
	}
}
