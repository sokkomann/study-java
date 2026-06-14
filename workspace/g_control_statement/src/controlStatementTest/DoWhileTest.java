package controlStatementTest;

import java.util.Scanner;

public class DoWhileTest {
	public static void main(String[] args) {
		String message = "1. 통신 요금 조회\n2. 번호 변경\n3. 통신사 변경\n0. 상담사 연결";
		
		Scanner sc = new Scanner(System.in);
		int choice = 0;
		
		do {								// 변수를 0으로 초기화했고, 화면에서 0번을 누르면
			System.out.println(message);	// 상담사 연결을 하기위해 종료함 -> while을 쓰면 안돌아가
			choice = sc.nextInt();			// 그럼 일단 실행해 -> dowhile
		} while(choice != 0);
	}
}
