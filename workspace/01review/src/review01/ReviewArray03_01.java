package review01;

import java.util.Scanner;

public class ReviewArray03_01 {
	public static void main(String[] args) {
//		7개의 정수를 입력받아 가장 큰 수와 두 번째로 큰 수를 출력하시오.
//		(단, 같은 숫자는 없다고 가정)
		
		int[] arData = new int[7];
		int max = 0, maxSecond = 0;
		String message = "정수 7개를 입력하세요.";
		Scanner sc = new Scanner(System.in);
		System.out.println(message);
		
		for (int i = 0; i < arData.length; i++) {
			arData[i] = sc.nextInt();
		}
		max = arData[0];
		maxSecond = arData[0];
		
		for (int i = 1; i < arData.length; i++) {
			if(max < arData[i]) {
				max = arData[i];
			}
		}
		for (int i = 1; i < arData.length; i++) {
			if(arData[i] != max && maxSecond < arData[i]) {
				maxSecond = arData[i];
			}
		}
		System.out.println("최대값:"+max+" , 두 번째로 큰 값:"+maxSecond);
	}
}
