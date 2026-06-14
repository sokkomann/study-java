package controlStatementTest;

import java.util.Scanner;

public class ForTask2 {
	public static void main(String[] args) {
//		1 ~ 10까지 합 출력
		
//		0 1 2 3 4 5 6 7 8 9 	i
//		1 2 3 4 5 6 7 8 9 10	i+1
		
		int sum01 = 0;
		for(int i=0; i<10; i++) {
			sum01 = sum01 + i+1;
		}
		System.out.println(sum01);
		
//		1 ~ n까지 합 출력 (n은 사용자가 입력)
		
		int num = 0;
		int sum02 = 0;
		Scanner sc = new Scanner(System.in);
		String message = "1부터 몇까지 더할건지 수 입력";
		System.out.println(message);		
		
		num = sc.nextInt();
//		n은5
//		0 1 2 3 4	a
//		1 2 3 4 5	a+1
		for(int i=0; i<num; i++) {
			sum02 = sum02 + i+1;
		}
		System.out.println(sum02);
	}
}













