package review01;

import java.util.Scanner;

public class Review02 {
	public static void main(String[] args) {
//		정수 3개를 입력받아 평균을 출력
		
		double result = 0;
		
		int num01 = 0;
		int num02 = 0;
		int num03 = 0;
		String message = "정수 3개를 입력하세요.";
		String example = "예)10 5 9";
		
		System.out.println(message);
		System.out.println(example);
		
		Scanner sc = new Scanner(System.in);
		
		num01 = sc.nextInt();
		num02 = sc.nextInt();
		num03 = sc.nextInt();
		
		result = (num01 + num02 + num03)/3.0;
		
		System.out.println("세 수의 평균은 "+result);
		
		sc.close();
	}
}
