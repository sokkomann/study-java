package list.test;

import java.util.ArrayList;
import java.util.Scanner;

class Studentt{
	private long id;
	private String name;
	private	int age;
	private	int score;
	
	public Studentt() {;}

	public Studentt(long id, String name, int age, int score) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.score = score;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", age=" + age + ", score=" + score + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Studentt other = (Studentt) obj;
		return id == other.id;
	}
	
	double getAverageScore(ArrayList<Studentt> data) {
		int total = 0;
		for (int i = 0; i < data.size(); i++) {
			total += data.get(i).score;
		}System.out.print("평균점수: ");
		return total / (double)data.size();
	}
	
	void showInfo(ArrayList<Studentt> data) {
		for (int i = 0; i < data.size(); i++) {
			System.out.print(i+1+"번 학생: "+data.get(i).name+"\n");
			System.out.println("나이: "+data.get(i).age);
			System.out.println("점수: "+data.get(i).score);
		}
	}
}

public class ArrayListTest05 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Studentt> students = new ArrayList<Studentt>();
		
		
		String nameMessage = "이름을 입력하세요.";
		String ageMessage = "나이를 입력하세요.";
		String scoreMessage = "점수를 입력하세요";
		String quitMessage = "프로그램을 종료합니다.";
		String countMessage = "번 학생의 ";
		int temp = 0;
		
		while(true) {
			if(temp == 3) {
				System.out.println(quitMessage);
				break;
			}
			System.out.println(temp+1+countMessage+nameMessage);
			String name = sc.next();
			
			System.out.println(ageMessage);
			int age = sc.nextInt();
			
			System.out.println(scoreMessage);
			int score = sc.nextInt();
			
			Studentt student = new Studentt();
			
			student.setName(name);
			student.setAge(age);
			student.setScore(score);
			
			students.add(student);
			temp++;
		}
		Studentt tool = new Studentt();
		tool.showInfo(students);
		System.out.println(tool.getAverageScore(students));
	}
}

