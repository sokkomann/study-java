package classTest02;
//화면
//학생의 과목 정보를 입력받은 뒤 총점과 평균을 출력한다.
//학생의 과목 정보는 생성자로 초기화한다.
//과목 정보는 점수와 과목명이 있으며, 학생 한 명당 여러 과목 정보를 가지고 있다.
//Student.java, Subject.java
public class ClassTask04_2 {
	public static void main(String[] args) {
		Subject_2[] arData = {
			new Subject_2("영어", 76),
			new Subject_2("수학", 96),
			new Subject_2("국어", 87)
		};
		Student_2 김민중 = new Student_2(arData);
		
		System.out.println(김민중.average);
		System.out.println(김민중.totalScore);
	}
}
