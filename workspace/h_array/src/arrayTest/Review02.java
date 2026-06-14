package arrayTest;

import java.util.Scanner;

public class Review02 {
	public static void main(String[] args) {
//		사용자에게 칸 수를 입력받고, 그 칸 수만큼 정수를 다시 입력받는다.
//      입력한 정수들의 평균값을 구한다.
		
		String message = "배열의 칸 수를 입력하세요.";
		String message02 = "배열의 값들을 칸 수 만큼 입력하세요";
		Scanner sc = new Scanner(System.in);
		
		System.out.println(message);

		int sumForAverage = 0;
		double average = 0;
		int yourNum = sc.nextInt();
		int[] arData = new int[yourNum];
		
		System.out.println(message02);
		for (int i = 0; i < arData.length; i++) {
			arData[i] = sc.nextInt();
		}
		for (int i = 0; i < arData.length; i++) {
			sumForAverage += arData[i];
		}
		average = sumForAverage / (double)yourNum;
		System.out.println("배열들의 합은 "+sumForAverage+"이고, "+yourNum+"만큼 나누면 "+average);
	}
}
