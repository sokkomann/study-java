package inputTest;

import java.util.Scanner;

public class InputTest02 {
	public static void main(String[] args) {
//		반려동물 이름을 입력받고 출력하기
		String petName = "";
		String message = "반려동물의 이름은 무엇인가요? ";		
		
		Scanner scanName = new Scanner(System.in);		// 입력하는걸 사용할거야
		
		System.out.print(message);
		petName = scanName.next();						// 입력한다.
		System.out.println("오래살아라 "+petName+"야");
	}
}
