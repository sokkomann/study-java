package methodTest;

import java.util.Scanner;

public class MethodTask06 {
//	두 정수의 나눗셈 후 몫과 나머지를 구해주는 메소드 
	
//	우리는 두개를 구해야하는데 리턴은 하나만 돼. 그럼?
//	두칸짜리 배열에 시작주소값을 전달해. 배열은 하나니까. 배열 두칸짜리에 각각 몫, 나머지를 담으면돼
	
	void divide(int number1, int number2, int[] arResult) {
	    if(number2 != 0) {	// 분모가 0이면 안되니까
	        arResult[0] = number1 / number2;	// 배열에 몫과 나머지를 담아서 가져오기
	        arResult[1] = number1 % number2;	// 리턴은 하나밖에 안되니까 배열에 담아서 주소를 찾아 담긴 값을 가져오면됨
	    }
	}
//	int[] divide(int number1, int number2) {
//		int[] arResult = new int[2];
//		
//		if(number2 != 0) {
//			arResult[0] = number1 / number2;
//			arResult[1] = number1 % number2;
//			return arResult;
//		}						// 리턴을 두번썼는데 돼요?
//		return null;			// 메소드는 리턴을 만나는 즉시 종료.
//	}
	
	public static void main(String[] args) {
		MethodTask06 m = new MethodTask06();
		
		int[] arResult = new int[2];
	    m.divide(10, 3, arResult);
	      
	    System.out.println(arResult[0]);		// 주소를 이용해서 담은 몫과 나머지를 가져옴
	    System.out.println(arResult[1]);
	}
}
