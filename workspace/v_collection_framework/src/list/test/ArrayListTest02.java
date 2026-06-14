package list.test;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

class Student{
	private String name;
	private long id;
	private int age;
	
	public Student() {;}

	public Student(String name, long id, int age) {
		super();
		this.name = name;
		this.id = id;
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", id=" + id + ", age=" + age + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return id == other.id;
	}
	
	void showInfo() {
		System.out.println(this.name+" / "+this.age);
	}
}

public class ArrayListTest02 {
	public static void main(String[] args) {
		ArrayList<Student> students = new ArrayList<Student>();
//		Student student1 = new Student();
//		Student s2 = new Student();
//		student1.name = "김민중";
//		student1.age = 28;
		
//		s2.showInfo("김민중",28);
		
//		student1.showInfo();
//		System.out.println(student1.name+" / "+student1.age);
		
//		Student student01 = new Student();
//		student01.setName("문진우");
//		student01.setAge(29);
//		
//		Student student02 = new Student();
//		student02.setName("망고");
//		student02.setAge(26);
//		
//		Student student03 = new Student();
//		student03.setName("혜진");
//		student03.setAge(27);
//		
//		students.add(student01);
//		students.add(student02);
//		students.add(student03);
//		
//		System.out.println(students.size());
//		for (int i = 0; i < students.size(); i++) {
//			students.get(i).showInfo();		// 61번 메소드임
//		}
		
		Scanner sc = new Scanner(System.in);
		String nameMessage = "이름을 입력하세요.";
		String ageMessage = "나이를 입력하세요.";
		String quitMessage = "프로그램을 종료합니다.";
		
		while(true) {
			System.out.print(nameMessage+" (done을 입력하면 종료합니다.) ");
			String studentName = sc.next();
			if(studentName.equals("done")) {
				System.out.println(quitMessage);
				break;
			}
			System.out.print(ageMessage+" ");
			int studentAge = sc.nextInt();
			
			Student student = new Student();
			
			student.setName(studentName);
			student.setAge(studentAge);
			
			students.add(student);
			
		}
		for (int i = 0; i < students.size(); i++) {
			students.get(i).showInfo();
		}
	}
}
