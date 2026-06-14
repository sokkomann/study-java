package interfaceTest;

public class Puppy extends AnimalAdapter{

	@Override
	public void showHands() {
		// TODO Auto-generated method stub
		System.out.println("멍멍! 손을준다.");
	}

	@Override
	public void sitDown() {
		// TODO Auto-generated method stub
		System.out.println("멍멍! 앉는다.");
	}

	@Override
	public void poop() {
		// TODO Auto-generated method stub
		System.out.println("멍멍! 지정된 곳에서 배변한다.");
	}
	
}
