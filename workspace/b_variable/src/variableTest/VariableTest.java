package variableTest;

public class VariableTest {
	public static void main(String[] args) {
		int x = 10; // x라는 저장공간이 만들어지고, 그 공간에 10이라는 값을 대입한다.
		float y = 3.5f; // 실수형의 기본은 double > 3.5는 8바이트 > 4바이트인 float으로 변경하려면 f를 붙여야함.
		char z = '3';
		String w = "한동석";
//		정수형, 변수명은 a, 값은 10, 단, 기본형으로 선언한다.
//      실수형, 변수명은 b, 값은 10.1563, 단, float으로 선언한다.
//      실수형, 변수명은 c, 값은 10.1563, 단, double로 선언한다.
//      문자형, 변수명은 d, 값은 A
//      문자열, 변수명은 e, 값은 ABC
		int iNum = 10;				
		float fNum = 10.1563F;
		double dNum = 10.1563;
		char ch01 = 'A';
		String st01 = "ABC";		// 여기서는 저장공간 왜? -> 앞에 자료형이 있고, 뒤에 대입연산자가 있음
		
		System.out.println(iNum);	// 여기서는 값 왜? -> 앞에 자료형도, 뒤에 대입연산자도 없음
		System.out.println(fNum);
		System.out.println(dNum);
		System.out.println(ch01);
		System.out.println(st01);

		
	}
}
