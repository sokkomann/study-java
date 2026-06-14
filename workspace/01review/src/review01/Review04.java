package review01;

import java.util.Scanner;

public class Review04 {
	public static void main(String[] args) {
//		섭씨 온도를 입력받아 화씨 온도로 변환하여 출력 (화씨 = 섭씨 × 1.8 + 32)
		
		double yourTemp = 0;
		double resultTemp = 0;
		
		String message = "섭씨 온도를 입력하세요.";
		
		System.out.println(message);
		
		Scanner sc = new Scanner(System.in);
		
		yourTemp = sc.nextDouble();
		resultTemp = yourTemp * 1.8 + 32;
		
		System.out.println(yourTemp+"도 -> "+resultTemp+"도");
		
		sc.close();
	}
}
