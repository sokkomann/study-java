package printTest;

public class PrintTest {
	public static void main(String[] args) {
		// System 은 대문자로 시작하니 클래스
		// print 는 뒤에 소괄호가 붙으니 메소드
		
//		주석은 Ctrl + / 
//		1.소스코드에 설명글을 작성할때
//		2.지금 당장 해당 코드를 사용하지 않을때
		
//		범위주석은 Ctrl + Shift + / , Ctrl + Shift + \
		/* 코드 중간에 있는 부분을 주석처리 할때 사용한다. */
		
//		제어문자
//		는 반드시 따옴표 안에서 작성한다.
//		\n : new line, 줄바꿈, 개행문자
//		\t : tab, 위 아래 줄 간격 맞춰 띄기
//		\" : 큰 따옴표 표현
//		\' : 작은 따옴표 표현
//		\\ : \ 표현
		
		
		//이름을 출력하는 부분
		System.out.print("\'한동석\n\"");
//		System.out.println("한동석");
		
		//나이를 출력하는 부분
		System.out.print("\\\t20살");
//		System.out.println("20살");
	}
}
