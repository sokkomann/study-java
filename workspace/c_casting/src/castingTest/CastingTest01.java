package castingTest;

public class CastingTest01 {
	public static void main(String[] args) {
//		자동 형변환
		System.out.println(5/2);
//		의 값은 2.5가 아닌 2 왜? -> 정수와 정수 = 정수
//		그럼 2.5가 나오게 하려면?
		System.out.println(5.0 / 2);
		System.out.println(5 / 2.0);
//		정수와 실수 = 실수
		
//		강제 형변환
		System.out.println(5 / (double)2);
		
//		아래의 출력 결과를 7이 나오게 수정해라.
		System.out.println(2.9 + 5);
		System.out.println((int)2.9 + 5);
//		2.9를 int형으로 강제형변환 > 정수 2가됨 -> 정수와 정수 = 정수
		
//		8.43 + 2.59 = 10 이 나오게 해라.
		System.out.println((int)8.43 + (int)2.59);
		System.out.println((int)(8.43+2.59)); // 는 11
	}
}
