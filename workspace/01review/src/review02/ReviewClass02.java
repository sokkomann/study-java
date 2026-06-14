package review02;

import java.util.Scanner;

//학생은 다음 정보를 가진다
//이름
//국어 점수
//영어 점수
//수학 점수
//총점
//평균
//이름 입력 시 "exit" 을 입력하면 프로그램을 종료한다.
//학생 정보는 최대 5명까지 저장할 수 있다.
//총점과 평균은 Student 생성자 안에서 자동 계산되도록 한다.
//마지막에 입력이 끝나면 아래 형식으로 출력한다:
//------ 학생 정보 ------
//홍길동 / 국어: 90 영어: 80 수학: 70 / 총점: 240 / 평균: 80.0
//김철수 / 국어: 100 영어: 95 수학: 88 / 총점: 283 / 평균: 94.33
class Student2{
	String name;
	int korean;
	int english;
	int math;
	int totalScore;
	double averageScore;
	
	public Student2() {;}

	public Student2(String name, int korean, int english, int math) {
		super();
		this.name = name;
		this.korean = korean;
		this.english = english;
		this.math = math;
		totalScore = korean + english + math;
		averageScore = totalScore / 3.0;
	}
	
}

public class ReviewClass02 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Student2[] arStudent = new Student2[5];
		int temp = 0;
		int korean = 0;
		int english = 0;
		int math = 0;
		
		while(true) {
			if(temp == arStudent.length) {
				System.out.println("최대 5명만 입력 가능함");
				break;
			}
			System.out.print(temp+1+"번째 학생 정보 이름 - 국어 - 영어 - 수학 순으로 입력: ");
			String name = sc.next();
			if(name.equals("exit")) {
				System.out.println("종료");
				break;
			}
			korean = sc.nextInt();
			english = sc.nextInt();
			math = sc.nextInt();
			
			arStudent[temp] = new Student2(name,korean,english,math);
			temp++;
		}
		for (int i = 0; i < temp; i++) {
			System.out.print(arStudent[i].name+" ");
			System.out.print(arStudent[i].totalScore+" ");
			System.out.print(arStudent[i].averageScore+" ");
		}
	}
}
