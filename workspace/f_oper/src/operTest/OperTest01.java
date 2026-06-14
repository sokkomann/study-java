package operTest;

public class OperTest01 {
	public static void main(String[] args) {
		
		boolean isTrue = 10 == 11; // = 은 대입연산자 == 은 관계연산자
								   // 관계연산자가 우선순위라서 값 false 가 나오고 그 값이 변수에 저장됨
		boolean condition = 10 == 11 && 10 <= 20;
		
		System.out.println(10 == 11); // 10 == 11 을 값으로 봐야한다.
		System.out.println(isTrue);
		System.out.println(condition);
		System.out.println(!condition);
	}
}
