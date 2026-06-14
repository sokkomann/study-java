package anonymousTest01;

public class Computer {
	public static void main(String[] args) {
//		인터페이스는 클래스가 아니야. 생성자가 없어 근데 생성자랑 똑같은 애가 있고 메소드가 있어..(이름뒤에 소괄호) 메소드 선언이야, 메소드는 클래스 안에있어. 
//		그럼 저 메소드 두개가 들어있는 중괄호 영역은 클래스 중괄호야. 근데 그 클래스 중괄호가 메소드안에(메인메소드) 만들어져있어 그게 익명내부클래스
		Game gm1 = new Game() {			
			
			@Override
			public void play() {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void exit() {
				// TODO Auto-generated method stub
				
			}
		};
	}
}
