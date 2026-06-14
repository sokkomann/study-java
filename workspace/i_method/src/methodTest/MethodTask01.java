package methodTest;

public class MethodTask01 {
//	1. 1 ~ 10까지 println()으로 출력하는 메소드

	void oTT(){
		for (int i = 0; i < 10; i++) {
			System.out.println(i+1);
		}
	}	
	void change(int[] data) {
		data[0] = 10;
	}
	public static void main(String[] args) {	
		MethodTask01 m = new MethodTask01();
		m.oTT();
		
		int[] data = {20};
		m.change(data);
		System.out.println(data[0]);
	}
}
