package arrayTest;

import java.util.Scanner;

public class Review03 {
	public static void main(String[] args) {
//     	당신은 3칸 방이 있는 건물의 주인이다.
//      각 방에는 세입자가 살고 있다.
//      방마다 월세를 받아서 총 월세와 평균 월세를 구해주는 프로그램을 만들고자 한다.
		
		double[] arRent = new double [3];
		double rentSum = 0.0;
		double average = 0.0;
		
		String message = "월세는 얼마인지 3번 입력하세요.단위는 만원이며, 소수점 가능";
		Scanner sc = new Scanner(System.in);
		System.out.println(message);
		
		for (int i = 0; i < arRent.length; i++) {
			arRent[i] = sc.nextDouble();
			rentSum += arRent[i];
		}

		average = rentSum / arRent.length;
		System.out.println("달마다 걷는 월세는 총 "+rentSum+"만원이고, 평균은 "+average+"만원 입니다.");		
	}
}
