package review01;

import java.util.Scanner;

public class ReviewMethod05 {
//  문제1) 문자열 message를 n번 println()으로 출력하는 메소드를 작성하세요.

	void prMessage(int num) {
		for (int i = 0; i < num; i++) {
			System.out.println("message");
		}
	}
	
	public static void main(String[] args) {

		ReviewMethod05 mm = new ReviewMethod05();
		Scanner sc = new Scanner(System.in);
		System.out.println("문자열 message를 n번만큼 출력합니다. 정수를 입력하세요.");
		
		int num = sc.nextInt();
		mm.prMessage(num);
	}
}
