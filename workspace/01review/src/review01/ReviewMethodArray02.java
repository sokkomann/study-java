package review01;

import java.util.Scanner;

public class ReviewMethodArray02 {
//	5명의 점수를 입력받아 A(90~100), B(80~89), C(70~79), D(60~69), F(<60) 각각 몇 명인지 계산
//	gradeResult[0] = A, [1] = B, [2] = C, [3] = D, [4] = F
	void grade(int[] score, int[] gradeCount) {
		for (int i = 0; i < score.length; i++) {
			if(score[i] >=90) {
				gradeCount[0]++;
			}else if(score[i] >=80) {
				gradeCount[1]++;
			}else {
				gradeCount[2]++;
			}
		}
	}
	
	public static void main(String[] args) {
		ReviewMethodArray02 m = new ReviewMethodArray02();
		Scanner sc = new Scanner(System.in);
		
		int[] arScore = new int[5];
		int[] gradeCount = new int[3];
		
		System.out.println("점수5개입력 ");
		
		for (int i = 0; i < arScore.length; i++) {
			arScore[i] = sc.nextInt();
		}
		m.grade(arScore, gradeCount);
		
		System.out.println("A:"+gradeCount[0]);
		System.out.println("B:"+gradeCount[1]);
		System.out.println("C:"+gradeCount[2]);
	}
}
