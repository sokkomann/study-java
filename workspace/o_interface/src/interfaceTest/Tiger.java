package interfaceTest;

//public class Tiger implements Animal {
public class Tiger extends AnimalAdapter {	

//	@Override
//	public void showHands() {					// 얘는 내가 구현을 하고싶지않아
//		System.out.println("내손이 사라진다");
//	}
//
//	@Override
//	public void sitDown() {						// 얘도 하고싶지않아 그렇다고 지우지는 못해 지우면 오류나 왜? 인터페이스니까.
//		System.out.println("내가 앉는다");
//	}

	@Override
	public void poop() {						// 그래도 나는 얘만 구현하고싶어... 그럼 어떻게하지? -> 추상클래스로 거쳐서 가자 -> 그리고 extends 로 상속받기
		System.out.println("어흥");
	}


}
