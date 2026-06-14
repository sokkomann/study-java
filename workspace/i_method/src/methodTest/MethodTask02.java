package methodTest;

public class MethodTask02 {
//	2. "홍길동"을 n번 println()으로 출력하는 메소드
	
	void printHong(int n){
	      for (int i = 0; i < n; i++) {
	         System.out.println("홍길동");
	      }
	   }
	public static void main(String[] args) {
		MethodTask02 m = new MethodTask02();
		m.printHong(10);
	}
}
