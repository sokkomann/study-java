package interfaceTest;

public interface Animal {		// 이건 인터페이스야.
	int eyes = 2;				// final 이 생략되어 있음. 인터페이스 자체가 상수랑 추상메소드만 가능함. 알아서 상수처리
	final static int nose = 1;	// static 도 생략되어 있음. 추상메소드는 구현이 안돼. 구현이 안된다는건 객체가 있을수 없음. = 메모리에 안올라감 -> static 이 있어야 클래스로 메모리에 올림
	
	void showHands();			
	abstract void sitDown();	// 메소드에는 abstract 가 생략되어 있음. 왜? 인터페이스 자체가 상수와 추상 메소드만 존재. 굳이 안써도 자연스레 상수와 추상 메소드인거야.
	void poop();				
	void eat();
//	void eat() {				// abstract 가 생략된 채 붙어있으니 애초에 구현화 불가능함 
//		
//	}
}
