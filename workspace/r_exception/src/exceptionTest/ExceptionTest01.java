package exceptionTest;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionTest01 {
	public static void main(String[] args) {
//		System.out.println(10 / 0);		// 오류가 날 수 있는 문장	Exception in thread "main" java.lang.ArithmeticException: / by zero
////																 at exceptionTest.ExceptionTest01.main(ExceptionTest01.java:5)	
//		System.out.println("반드시 실행해야 하는 문장");
		
//		try {
//			System.out.println(10 / 0);
//		} catch(ArithmeticException e) {
//			System.out.println("0으로 못나누잖아");
//		} finally {
//			System.out.println("반드시 실행해야 하는 문장");
//		}
		
//		사용자에게 정수 1개를 입력받고 출력한다.
//		만약, 사용자가 정수가 아닌 문자열을 입력하면 런타임 오류가 발생한다.
//		이때, 예외 처리를 사용해서 프로그램이 강제 종료되는 것을 막아본다.
//      nextInt()사용
		
		Scanner sc = new Scanner(System.in);
		int number01 = 0;
		System.out.println("정수를 1개 입력하세요.");
		
		try {
			number01 = sc.nextInt();
			System.out.println(number01);
		} catch(InputMismatchException err) {
			System.out.println("정수를 입력해야지");		
		} catch(Exception err) {					// catch(예외클래스명 객체명){~~} 하고서 마지막 catch 에 catch(Exception err) 를 꼭 써준다
			err.printStackTrace();					// 이렇게 해야 내가 예상한 예외가 안더라도 예외라는 상황을 알려준다.
		} 											// Exception 은 모든 예외클래스들의 부모클래스임. -> 업캐스팅
													// Exception 을 사용하면 finally 필요가 굳이?
	}														
	
}
