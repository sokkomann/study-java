package controlStatementTest;

public class WhileTest1 {
	public static void main(String[] args) {
//		문제처럼 반복횟수를 알수있으면 for문 사용
		
//		while문은 반복횟수를 모를때 사용 (문제처럼 사용하는게 아님) 
//		ex) 키오스크 - 카페 오픈해서 키오스크 몇번 쓸지 알수있어? no -> while문사용
//		이름 10번 출력
//		while문 사용
		
//		while 문은 초기식x 증감식x -> 우리가 직접 변수를 선언해서 사용해야 함
		
		int count = 0;
		while(count != 10) {		// 참일때 실행 카운트가 10이 되면 탈출
			System.out.println("김민중");
			count++;
		}
	}
}
