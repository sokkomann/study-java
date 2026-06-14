package controlStatementTest;

public class ForTask3 {
	public static void main(String[] args) {
//      0 1 2 3 0 1 2 3 0 1 2 3 출력
		
//		12번 반복할것.
//		0 1 2 3 4 5 6 7 8 9 10 11
//		0 1 2 3 0 1 2 3 0 1  2  3
		for(int i=0;i<12;i++) {
			System.out.print(i%4+" ");
		}
		
//		개발에서 범위가 나온다면 --> 나머지 % 활용
//		x를 n으로 나눴을때 나머지의 범위는 0 ~ n-1
	}
}
