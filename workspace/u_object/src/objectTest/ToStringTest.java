package objectTest;

public class ToStringTest {
	public static void main(String[] args) {
		Student student = new Student();
		
		System.out.println(student);
		System.out.println(student.toString());
		
//		그동안 클래스에 접근한 객체를 출력하면 주소가 나왔다. 근데 사실 그 뒤에는 toString()이 생략되어 있었다.
//		1. 모든클래스의 부모클래스는 Object 2. 우리는 toString() 이란 메소드를 만든적이 없다.
//		--> toString() 은 Object 클래스의 필드메소드. 그럼 우리는 toString() 을 어떻게 이용할까
//		--> toString() 을 반드시 자식클래스(우리가 만들 클래스)에서 재정의를 해준다. 
//		왜? 편하라고. 프로그램을 만들다가 객체마다 잘 접근이 되었는지 출력으로 확인 해주는데 더 편해짐
//		그럴때 우리가 그동안 해왔던 주소값출력인 toString()을 재정의 해주면 아주 편해진다. = 메소드로 접근한다. = private
//		우리의 약속 1. 필드들을 private 으로 한다. 2. 기본생성자를 만들어준다. 3. 게터 세터를 만들어준다. 4. toString() 을 재정의 해준다. 5. equals() 를 재정의 해준다.
		
//		toString() 재정의 단축키 - Alt + Shift + s -> s
	}
}
