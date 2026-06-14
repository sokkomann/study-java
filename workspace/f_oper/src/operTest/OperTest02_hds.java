package operTest;

import java.util.Scanner;

public class OperTest02_hds {
   public static void main(String[] args) {
//      두 정수를 입력받고 대소 비교
	   	int number1 = 0, number2 = 0;	// 입력받을 정수 2개를 담을 변수 초기화
	   	String message = "두 정수를 입력해주세요.";	// 안내메세지
	   	String example = "예) 2 3";
//      int result = 0;			// 크기 비교후 숫자만 출력할거면 결과를 int로 설정
	   	String result = null;	// 깔끔하게 문자열을 넣어서 출력할거니까 문자열로 결과 변수를 선언,초기화
	   	Scanner scanner = new Scanner(System.in);	
      
	   	System.out.println(message);	// 안내메세지 출력
	   	System.out.println(example);
      
	   	number1 = scanner.nextInt();	// next(); 는 문자열을 입력받지만, nextInt(); 는 정수를 입력받는다.
	   	number2 = scanner.nextInt();	// -> 강제형변환 필요없이 바로 정수형 변수에 저장가능.
      
//      더 큰 값을 출력
//      두 수가 같으면 "두 수가 같습니다" 출력
	   	result = number1 < number2 ? "더 큰 값: " + number2 // 문자열과 정수 결과는 문자열
	   			: number1 == number2 ? "두 수가 같습니다." : "더 큰 값: " + number1;
	   	System.out.println(result);
	   	
//	   	삼항연산자 이용. 값으로 봐야한다. 값이라고 숫자를 생각하면 안됨. 숫자 외것도 값이다.
      
   }
}







