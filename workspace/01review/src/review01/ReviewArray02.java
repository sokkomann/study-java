package review01;

import java.util.Scanner;

public class ReviewArray02 {
	public static void main(String[] args) {
//		5명의 점수를 입력받아 평균 점수와 최고점, 최저점을 출력하시오.
//		(평균은 double로 계산)
		
		int[] arData = new int[5];
		int max = 0, min = 0;
		double sumForAverage = 0.0;
		double average = 0.0;
		String message = "5명의 점수를 입력하세요.";
		Scanner sc = new Scanner(System.in);
		
		System.out.println(message);
		
		for (int i = 0; i < arData.length; i++) {
			arData[i] = sc.nextInt();
			sumForAverage += arData[i];
		}
		max = arData[0];
		min = arData[0];
		average = sumForAverage / arData.length;
		
		for (int i = 1; i < arData.length; i++) {
			if(max < arData[i]) {
				max = arData[i];
			}
			if(min > arData[i]) {
				min = arData[i];
			}
		}
		System.out.println("평균:"+average+" 최고점:"+max+" 최하점:"+min);
	}
}
