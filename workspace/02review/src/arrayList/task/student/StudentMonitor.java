package arrayList.task.student;

public class StudentMonitor {
	public static void main(String[] args) {
		StudentService studentService = new StudentService();
		
		studentService.addStudent(new Student(1, "민수", 80));
		studentService.addStudent(new Student(2, "지은", 90));
		studentService.addStudent(new Student(3, "상현", 65));
		studentService.addStudent(new Student(4, "정민", 70));
		
//		System.out.println(DBConnecter.students);
		
		System.out.println(studentService.getAverageScore());
	}
}
