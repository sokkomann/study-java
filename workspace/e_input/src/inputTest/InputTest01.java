package inputTest;

import java.util.Scanner;

public class InputTest01 {
   public static void main(String[] args) {
//      이름을 입력받고 출력하기
//      String nameMessage = "이름: ";	// 이름을 입력받기 위해 안내멘트
//      String name = null;				// 입력받을 이름을 저장할 변수 선언, 초기화
//      
//      Scanner sc = new Scanner(System.in);				// 입력준비
//      System.out.print(nameMessage);			// 멘트 출력
//      name = sc.next();									// 입력을 받는다	
//      System.out.println("반갑습니다 " + name + "님");		// 결과물 출력
      
	   
//      next()는 공백 혹은 줄바꿈(엔터)를 구분점으로 문자열을 분리 -> 이번에는 성을 입력후 공백입력(스페이스)or줄바꿈(엔터), 그다음 이름 입력
//      String nameMessage = "이름: ";		
//      String lastName = null, firstName = null;	// 성과 이름을 저장할 각각의 변수 선언, 초기화
//      String name = null;							// 입력받을 두개(성,이름)을 연결한걸 저장할 변수
//      
//      Scanner sc = new Scanner(System.in);
//      
//      System.out.print(nameMessage);	// 안내멘트 출력
//      lastName = sc.next();			// 김 민중 으로 입력시 공백을 기준으로 분리하기 때문에
//      firstName = sc.next();			// 김>첫상자 민중>둘째상자
//      
//      name = lastName + firstName;	// 첫째+둘째상자 붙여서(=name변수) 김민중 출력
//      
//      System.out.println("반갑습니다 " + name + "님");
      
	   
//      nextLine()은 공백문자도 값으로 취급 -> 그대로 입력받는다.	
	   	String nameMessage = "이름: ";
	   	String name = null;
      
	    Scanner sc = new Scanner(System.in);				// 김 민 중 입력하면 김 민 중 출력
	    System.out.print(nameMessage);						// 띄어쓰기까지 출력
	    name = sc.nextLine();								// 엔터는 안됨(입력을 한번 하니까)
	    System.out.println("반갑습니다 " + name + "님");
   }
}





