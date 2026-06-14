package methodTest;

import java.util.Scanner;

public class MethodTask05 {
//	1 ~ n까지의 합을 구해주는 메소드
	
	int sum1ToN(int n){
		int total = 0;
		for (int i = 0; i < n; i++) {
			total += i+1;
		}
		return total;
	}
	public static void main(String[] args) {
		MethodTask05 m = new MethodTask05();
		
		String message = "n입력: ";
		System.out.println(message);
		Scanner sc = new Scanner(System.in);
		int yourNum = sc.nextInt();
		int result = m.sum1ToN(yourNum);

//		int result = m.sum1ToN(100);
		System.out.println(result);
	}
}
