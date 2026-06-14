package classTest;

class A {		// 형태 - 클래스 클래스명 중괄호 // A라는 영역이 생긴거, 안에 작성하면 작성한게 필드가 되고, 
//	전역변수(global variable)는 자동초기화. Heap 메모리에 실리니까(힙메모리는 자동초기화-배열떠올리기)		
	int data;	// 클래스에서 선언한 데이터랑 메소드에서 선언한 데이터랑 메모리에 할당되는곳이 다름 - 이름이 같아도 무관
//	5번라인은 클래스 소관. 프로그램이 종료시 메모리에서 사라져
	
//	지역변수가 전역변수보다 생명주기가 짧음
	void printData() {
//		지역변수: 클래스말고 다른영역에서 선언한 애들
//		지역변수(local variable)는 직접초기화 
		int data = 10;	// 얘는 메소드 소관.
//		해당 영역이 끝날때 - 닫는 중괄호} 를 만날 때 메모리에서 사라져
		System.out.println(data);	// 항상 가까운 지역변수를 씀
		System.out.println(this.data);	// this가 붙으면 클래스의 필드가 담긴 주소의 data. 그냥 클래스 밑에 있는 data
		System.out.println(this);	// a1이나 a2의 주소값이 있음
	}								// this에는 접근한 객체의 주소값이 있잖아
}



public class ClassTest01 {
	public static void main(String[] args) {
		A a1 = new A();	// 생성자 선언안했는데 기본생성자 만들어짐. 대신 내가 직접만들면 사라짐
		A a2 = new A();	// new 생성자로 인해 필드가 담긴 주소값이 a1 a2에 서로 다른주소로 담김
		
		System.out.println(a1);	// 주소 출력됨
		a1.data = 100;	// 객체명.필드명 -> 필드가 담긴 주소에 있는 (data)값에 담김 100이
		a1.printData();	// printData 로 a1의 주소가 전달됨 a1에 주소 담겨있잖아
		
		System.out.println(a2);
		a2.data = 20;
		a2.printData();
	}
}
