package operTest;

import java.util.Scanner;

public class OperTest03 {
	public static void main(String[] args) {
//      심리 테스트
//      
//      Q. 당신이 좋아하는 색을 선택하세요.
//      1. 빨간색
//      2. 노란색
//      3. 검은색
//      4. 흰색
//      
//      빨간색 : 불같고 열정적이고 적극적이다.
//      노란색 : 발랄하고 밝고 귀엽고 개성있고 착하다.
//      검은색 : 묵묵하고 든든하고 냉철하고 멋지다.
//      흰색 : 천사같고 깔끔하고 정리를 좋아하고 배려심이 많다.
		
//		1. 결과값(문자열)을 나타낼 변수, 저장할 변수 설정
//		2. 입력받을 숫자를 저장할 변수 설정
//		3. 입력받기 전 안내 메세지 출력
//		4. 입력받는다.
//		5. 삼항연산자를 사용해 값을 출력될 변수에 저장
//		6. 출력한다.
		int yourColor = 0;
		String message = "Q. 당신이 좋아하는 색을 선택하세요.";
		String choiceMessage = "1.빨간색\n2.노란색\n3.검은색\n4.흰색"	;
		String result = null;
		String choiceRed = "불같고 열정적이고 적극적이다.";
		String choiceYellow = "발랄하고 밝고 귀엽고 개성있고 착하다.";
		String choiceBlack = "묵묵하고 든든하고 냉철하고 멋지다.";
		String choiceWhite = "천사같고 깔끔하고 정리를 좋아하고 배려심이 많다.";
				
		System.out.println(message);
		System.out.println(choiceMessage);
		Scanner sc = new Scanner(System.in);
			
		yourColor = sc.nextInt();
		
		result = yourColor == 1 ? choiceRed : yourColor == 2? choiceYellow : yourColor == 3 ? choiceBlack 
				: yourColor == 4 ? choiceWhite : "1부터 4만 입력해";
		System.out.println(result);
	}
}
