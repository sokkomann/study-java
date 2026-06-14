package inputTest;

import java.util.Scanner;

public class InputTest04 {
	public static void main(String[] args) {
//		나이와 이름을 입력받고 출력하기
		
//		1. 이름과 나이를 담을 변수를 선언한다. 16-17
//		2. 입력받기 전 안내 메세지를 담는다. 18-19
//		3. 입력할 준비를 한다. 21
//		4. 안내 메세지를 출력한다. 22-23
//		5. 입력받는다. 25-26
//		6. 결과를 출력한다. 28
		
		int age = 0;
		String yourName = null;
		String message = "이름과 나이를 순서대로 입력하세요.";
		String example = "예) 홍길동 20";
		
		Scanner sc = new Scanner(System.in);
		System.out.println(message);
		System.out.println(example);
		
		yourName = sc.next();
		age = Integer.parseInt(sc.next());	// 입력받은 숫자 문자열을 정수로 강제형변환

		System.out.println("반갑습니다. "+age+"세 "+yourName+"님");

	}
}
