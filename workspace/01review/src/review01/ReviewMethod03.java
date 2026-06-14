package review01;

import java.util.Scanner;

public class ReviewMethod03 {
//	정수 n을 입력받아 1부터 n까지의 숫자 중 3의 배수의 개수를 구해주는 메소드를 작성하시오.
//	예) n = 10 → 3, 6, 9 → 3개
	int multi3(int num) {
		int count = 0;
		for (int i = 0; i < num; i++) {
			if((i+1) % 3 == 0) {
				count++;
			}
		}
		return count;
	}
	
	public static void main(String[] args) {
		ReviewMethod03 m = new ReviewMethod03();
		Scanner sc = new Scanner(System.in);
		
		System.out.println("1부터 입력한 정수까지 3의 배수의 개수를 구합니다. 정수를 한개 입력하세요.");
		int num = sc.nextInt();
		int result = m.multi3(num);
//		System.out.println(result);
		for (int i = 0; i < num; i++) {
			if((i+1) % 3 == 0) {
				System.out.print(i+1);
				if(i+3 <= num) {
					System.out.print(", ");
				}
			}
		}
		System.out.println(" -> "+result+"개");
	}
}
