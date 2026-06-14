package review02;
//	이름 입력: 홍길동
//	나이 입력: 20
//	이름 입력: 김철수
//	나이 입력: 25
//	이름 입력: exit
//	입력 종료
//	----- 저장된 학생 -----
//	홍길동 / 20
//	김철수 / 25

class Student {
	String name;
	int age;
	
	public Student() {;}

	public Student(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
}

public class ReviewClass01 {
	public static void main(String[] args) {
		Student[] arStudent = {
			new Student("홍길동",20),
			new Student("김철수",25)
		};
		System.out.println("----저장된 학생----");
		for (int i = 0; i < arStudent.length; i++) {
			System.out.println(arStudent[i].name+" / "+arStudent[i].age);
		}
	}
}
