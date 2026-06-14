package methodTest;

public class MethodTask04 {
//  세 정수의 뺄셈 메소드
	
	int numMinus(int num01, int num02, int num03){
		return num01 - num02 - num03;
	}
	
	
	public static void main(String[] args) {
		MethodTask04 m = new MethodTask04();
		int result = m.numMinus(100, 10, 50);
		System.out.println(result);
	}
}
