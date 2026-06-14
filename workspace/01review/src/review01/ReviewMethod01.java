package review01;

import java.util.Scanner;

public class ReviewMethod01 {
//	정수 n을 입력받아 1부터 n까지의 홀수의 합을 구해주는 메소드를 작성하시오.
//	예) n = 10 → 1 + 3 + 5 + 7 + 9 = 25
	int sumOdd(int num) {
		int sum = 0;
		for (int i = 0; i < num; i++) {
			if((i+1) % 2 == 1) {
				sum += i+1;
			}
		}
		return sum;
	}
	public static void main(String[] args) {
		ReviewMethod01 m = new ReviewMethod01();
		Scanner sc = new Scanner(System.in);
		System.out.println("정수를 하나 입력하세요");
		int result = 0;
		int num = sc.nextInt();
		
		result = m.sumOdd(num);
		
		System.out.println(result);
	}
}
