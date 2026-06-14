package controlStatementTest;

public class ForTest {
	public static void main(String[] args) {
//		초기값을 0, 1씩 증감으로 고정
		
//		이름 10번 출력해보자
//		첫 번째 반복: i = 0
//		두 번째 반복: i = 1
//		세 번째 반복: i = 2
//		...
//		열 번째 반복: i = 9
//		for(int i = 0; i < 10; i = i + 1) {
//			System.out.println(i+1+"김민중");
//		}
		
//		이름 10번 출력, 이름앞에 번호를 10부터 1까지 출력해보자
		
//		첫번째 0 -> 10
//		두번째 1 -> 9
//		세번째 2 -> 8
//		열번째 9 -> 1
		for(int a = 0; a < 10 ; a = a + 1) {
			System.out.println(10 -a+"김민중");		// 10에서 -a 를 더한다고 생각하면 더편함.
		}
	}
}
