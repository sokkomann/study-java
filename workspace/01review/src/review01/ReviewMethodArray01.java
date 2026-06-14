package review01;

import java.util.Scanner;

public class ReviewMethodArray01 {
//	직원 5명의 월급을 입력받아 총 급여, 평균 급여, 최고 급여, 최저 급여 
//	→ 결과를 배열에 담아 반환하는 메소드 작성
	void calSal(double[] sal, double[] resultSal) {
		double sum = 0.0;
		double max = sal[0];
		double min = sal[0];
		for (int i = 0; i < sal.length; i++) {
			sum += sal[i];
		}
		for (int i = 1; i < sal.length; i++) {
			if(max < sal[i]) {
				max = sal[i];
			}
			if(min > sal[i]) {
				min = sal[i];
			}
		}
		resultSal[0] = sum;
		resultSal[1] = sum / resultSal.length;
		resultSal[2] = max;
		resultSal[3] = min;
	}
	
	
	public static void main(String[] args) {
		ReviewMethodArray01 mm = new ReviewMethodArray01();
		Scanner sc = new Scanner(System.in);
		System.out.println("5명의 급여를 입력하세요");
		
		double[] salary = new double[5];
		double[] arResult = new double[4];
		
		for (int i = 0; i < salary.length; i++) {
			System.out.print("직원"+(i+1)+"의 월급:");
			salary[i] = sc.nextDouble();
		}
		mm.calSal(salary, arResult);
		
		System.out.println("직원들 급여 합계:"+arResult[0]);
		System.out.println("직원들 급여 평균:"+arResult[1]);
		System.out.println("직원들 급여 최대:"+arResult[2]);
		System.out.println("직원들 급여 최소:"+arResult[3]);
	}
}
