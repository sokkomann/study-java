package inputTest;

import java.util.Scanner;

public class InputTest05_01 {
	public static void main(String[] args) {
//		두 정수를 입력받은 뒤 곱셈의 결과가 30보다 큰지 검사한다.
//		1. 30보다 클때 : "30보다 큽니다." 출력
//		2. 30보다 작을때 : "30보다 작습니다."출력
//		3. 30과 같을 때는 없다고 가정한다.
		
		int num01 = 0;
		int num02 = 0;
		int result = 0;
			
		String up30Message = "30보다 큽니다.";
		String down30Message = "30보다 작습니다.";
		String resultMessage = null;
		String message = "두 정수를 입력하세요.";
		String example = "예)1 5";
		
		boolean up30 = false;
		boolean down30 =false;
		
		System.out.println(message);
		System.out.println(example);
		
		Scanner sc = new Scanner(System.in);
		
		num01 = sc.nextInt();
		num02 = sc.nextInt();
		
		result = num01 * num02;
		
		up30 = result > 30;
		down30 = result < 30;
		
		resultMessage = up30 ? num01+"x"+num02+"="+result+" 이므로 "+up30Message 
				: down30 ? num01+"x"+num02+"="+result+" 이므로 "+down30Message : "다시 입력하세요.";
		
		System.out.println(resultMessage);
	}
}
