package castingTest;

public class CastingTest03 {
	public static void main(String[] args) {
		System.out.println(Integer.parseInt("10") + 4);
		// "10" 은 클래스임 (String 이니까)
		// 클래스를 형변환 하는법은 클래스(인티저)와 메소드(파스인트)를 사용
		// int number = Integer.parseInt("10") + 8;
		// 에서 number 는 저장공간 -> 앞에 자료형, 뒤에 대입연산자
		// Integer.parseInt("10") 는 값. (클래스가 아님)
		// 그럼 결과는 정수 18
		
//		"11" + "21" = 32
		int num01 = Integer.parseInt("11");
		int num02 = Integer.parseInt("21");
		int sum = num01 + num02;
		String message = "11 + 21 = ";
		
		System.out.println(sum);
		System.out.println(message + sum);

	}
}
