package methodTest;

public class MethodTest01 {		// 메소드는 클래스 안에서 선언
//	f(x) = 2x + 1 메소드를 만들어보자
	int f(int x) {
	      int result = 2 * x + 1;
	      return result;
	   }
	
//	이 라인은 main 메소드 선언임 - 중괄호가 있으니까.
	public static void main(String[] args) {// 11번라인은 중괄호 밖이니까 선언 
// 이 메소드는 개발자가 사용하지 않고 컴파일러가 사용하는 메소드임
		
		
//		f(3); -> 오류남 main메소드는 static 이 붙어있으니 가장 머저 메모리에 올라간다.(할당된다)
		
//		일반 메소드를 static 메소드에서 사용하기 위해선 두가지 방법이 있음
//		1. 일반 메소드에 static을 작성하여 같은 시간대에 메모리로 올려준다.
//		2. 일반 메소드가 소속된 클래스(여기선 MethodTest01)를 Heap메모리에 할당(new-어제배움)해서 static이 찾을 수 있도록 한다.
//		즉, 메소드의 소속을 알려준다. 
//		그니까 static이 붙어있으면 이 중괄호 영역은 static 영역이고, 이 static 영역에서 뭔가를 쓰면 Heap이라는 메모리에서 찾을수있음
		
		MethodTest01 m = new MethodTest01(); // Heap메모리에 할당
//		Scanner sc = new Scanner(System.In); 을 떠올리자	// 이것도 그동안 힙메모리에 할당한것.
		int result = m.f(3);
		System.out.println(result);
		System.out.println(m.f(5));
	}
}
