package review01;

import java.util.Scanner;

public class ReviewMethod02_01 {
//	정수 n을 입력받아 n의 팩토리얼 값을 구해주는 메소드를 작성하시오.
//	예) n = 5 → 5 × 4 × 3 × 2 × 1 = 120
	
	int fact(int num) {
		int total = 1;
		
		for (int i = 0; num - i > 0; i++) {
			total *= (num-i);
		}		
		return total;
	}
	
	public static void main(String[] args) {

		ReviewMethod02_01 m = new ReviewMethod02_01();
		Scanner sc = new Scanner(System.in);
		System.out.println("정수를 입력하세요.");
		int num = sc.nextInt();
		
		int result = m.fact(num);
		System.out.print("n = "+num+" -> ");
		for (int i = 0; num - i > 0; i++) {
			System.out.print(num-i);
			if(num-i > 1) {
				System.out.print(" x ");
			}
		}
		System.out.println(" = "+result);
	}
}
