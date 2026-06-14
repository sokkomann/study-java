package review01;

import java.util.Scanner;

public class Review01 {
	public static void main(String[] args) {
//		조건문 전까지 11월30일
//		반지름을 입력받아 원의 넓이를 계산하여 출력
		
		double area = 0;
		double circle = 0;
		
		String message = "원의 반지름을 입력하세요.";
		String message2 = "단, 단위는 cm이다.";
		String resultMessage = "원의 넓이는 ";
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println(message+"\n"+message2);
		circle = sc.nextDouble();
		
		area = circle * circle * 3.14;
		
		System.out.println(resultMessage+area+"cm^2 입니다.");
		
		sc.close();
	}
}
