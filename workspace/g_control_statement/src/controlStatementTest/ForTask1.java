package controlStatementTest;

public class ForTask1 {
	public static void main(String[] args) {

//		반복문의 핵심은 반복횟수 최소화이다.
		
//		1 ~ 100까지 출력
//		100 ~ 1까지 출력
//		1 ~ 100까지 짝수만 출력
		
//		for(int i=0; i<100; i++) {
//			System.out.println(i+1);
//		}
		
//		for(int i=0; i<100; i++) {
//			System.out.println(100-i);
//		}
		
//		i=0 1 홀
//		i=1 2 짝
//		i=2 3 홀
//		i=99 100 짝
		for(int i=0; i<50; i++) {		// 50번만 반복
			System.out.println((i+1)*2);		
		}
		
//		모듈러스 (%): 나머지 연산자
//		짝수는 2로 나눴을때 나머지가 0, 홀수는 나머지가 1
//		1 ~ 100까지 중 짝수만 출력(100번을 반복)
//		i값 0 ~ 99 + 1 -> 1 ~ 100
		
		for(int i=0; i<100; i++) {
			if(i % 2 == 1) {
	            System.out.println(i + 1);   
			}
		}
	}
}
