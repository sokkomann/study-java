package arrayList.task.student;

import java.util.ArrayList;

import arrayList.task.DBConnecter;

public class StudentService {
//	전달받은 student를 리스트에 추가	
	public void addStudent(Student student) {
		DBConnecter.students.add(new Student(student));
	}
//	전체 수강생 점수 평균 반환
	public double getAverageScore() {
		double average = 0.0;
		int totalScore = 0;
		for (int i = 0; i < DBConnecter.students.size(); i++) {
			totalScore += DBConnecter.students.get(i).getScore();
		}
		average = totalScore / (double)DBConnecter.students.size();
		return average;
	}
//	평균 점수 이상인 수강생만 담아서 반환
//	반환용 ArrayList는 새로 생성
//	원본 리스트는 변경 ❌
	public ArrayList<Student> overAverageStudent () {
		ArrayList<Student> overAverageStudents = new ArrayList<Student>();
		for (int i = 0; i < DBConnecter.students.size(); i++) {
			if((double)DBConnecter.students.get(i).getScore() >= getAverageScore()) {
				overAverageStudents.add(new Student(DBConnecter.students.get(i)));
			}
		}
		return overAverageStudents;
	}
}
