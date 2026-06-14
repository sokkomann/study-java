package operTest;

import java.util.Scanner;

public class OperTest03_hds {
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

      String title = "Q. 당신이 좋아하는 색을 선택하세요.";		// 입력받기전 안내메세지 준비
      String menu = "1. 빨간색\n2. 노란색\n3. 검은색\n4. 흰색";
      
      Scanner sc = new Scanner(System.in);	// 입력준비
      
      int choice = 0;	// 입력받을 정수를 저장할 변수 초기화
      
      String redMessage = "불같고 열정적이고 적극적이다.";
      String yellowMessage = "발랄하고 밝고 귀엽고 개성있고 착하다.";
      String blackMessage = "묵묵하고 든든하고 냉철하고 멋지다.";
      String whiteMessage = "천사같고 깔끔하고 정리를 좋아하고 배려심이 많다.";	// 입력값에 따라 달라질 결과메세지들(문자열=클래스)준비
      String errorMessage = "다시 시도해주세요.";		// 입력값이 선택지를 벗어날때(오류)
      String resultMessage = null;	// 결과로 출력이 될 변수를 초기화 - 
      
      boolean redCondition = false;		// 삼항연산자 형태는 '조건식 ? 참값 : 거짓값', 조건식은 값이니까 
      boolean yellowCondition = false;	// 우리는 조건식 자리에 true 혹은 false 가 들어갈거임(비교 연산 없이)
      boolean blackCondition = false;	// 정수형 변수를 0으로 초기화 하는것처럼
      boolean whiteCondition = false;	// 논리형 변수는 false 로 초기화한다.
      
      System.out.println(title);	// 안내메세지 출력
      System.out.println(menu);
      
      choice = sc.nextInt();	// 값을 입력받는다.
      
      redCondition = choice == 1;		// choice == 1 을 '값'으로 봐야함 -> true 거나 false 거나.
      yellowCondition = choice == 2;	// 그 값(true/false)을 논리형 변수에 저장
      blackCondition = choice == 3;		// 최소 3개는 false임.
      whiteCondition = choice == 4;
      
      resultMessage = redCondition ? redMessage :	// ~Condition 변수들은 true/false 둘중 하나임
         yellowCondition ? yellowMessage :			// 값으로 봐야해
            blackCondition ? blackMessage :
               whiteCondition ? whiteMessage :
                  errorMessage;						// 모두 false 면 오류메세지를 출력할 변수에 저장 

      System.out.println(resultMessage);			// 결과 출력
      
   }
}

