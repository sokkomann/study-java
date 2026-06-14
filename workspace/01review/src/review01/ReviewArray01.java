package review01;

import java.util.Scanner;

public class ReviewArray01 {
	public static void main(String[] args) {
//		10개의 정수를 입력받아 짝수의 개수와 홀수의 개수를 출력하시오.
//		(배열에 저장 후 반복문으로 검사)
		
		int countEven = 0, countOdd = 0;
		int[] arData = new int[10];
		String message = "배열에 저장할 정수 10개를 입력하세요";
		Scanner sc = new Scanner(System.in);
		
		System.out.println(message);
		for (int i = 0; i < arData.length; i++) {
			arData[i] = sc.nextInt();
		}
		
		for (int i = 0; i < arData.length; i++) {
			if(arData[i] % 2 == 0) {
				countEven++;
			}
			else {
				countOdd++;
			}
		}
		System.out.println("짝수: "+countEven+"개, 홀수: "+countOdd+"개");
	}
}
