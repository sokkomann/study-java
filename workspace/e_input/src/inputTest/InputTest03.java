package inputTest;

import java.util.Scanner;

public class InputTest03 {
	public static void main(String[] args) {
//		3개의 정수를 한 번에 입력받은 후 덧셈 결과 출력
		
////		1. 3개의 정수를 담을 변수를 선언한다.
//		int number01 = 0;
//		int number02 = 0;
//		int number03 = 0;
////		2. 사용자에게 출력할 메세지를 담는다.
//		String message = "3개의 정수를 입력하세요.";
//		String example = "예) 3 2 4";
////		3. 3개의 정수를 더한 결과를 담을 변수를 선언한다.
//		int result = 0;
////		4. 입력할 준비를 한다.(Scanner)
//		Scanner sc = new Scanner(System.in);
////		5. 사용자에게 메세지를 출력한다.
//		System.out.println(message);
//		System.out.println(example);
////		6. 정수 3개를 입력받는다.
//		number01 = Integer.parseInt(sc.next());		// 입력받음과 동시에 문자열(클래스) -> 정수로 강제형변환
//		number02 = Integer.parseInt(sc.next());
//		number03 = Integer.parseInt(sc.next());
////		7. 모든 정수를 더한 뒤 결과를 변수에 담는다.
//		result = number01 + number02 + number03;	// 정수 3개를 더한(연산) 값을 result 변수에 저장(대입)
////		8. 결과를 출력한다.
//		System.out.println(result);

		String message = "정수 3개를 입력하세요 : ";
		String example = "예)15 19 31";
		
		Scanner sc = new Scanner(System.in);
		System.out.println(message);
		System.out.println(example);
		
		int num01 = Integer.parseInt(sc.next());
		int num02 = Integer.parseInt(sc.next());
		int num03 = Integer.parseInt(sc.next());
		int sum = num01 + num02 + num03;

		System.out.println(num01+"+"+num02+"+"+num03+"="+sum+"입니다.");
		
	}
}
