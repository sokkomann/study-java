package methodTest;

import java.util.Iterator;

public class MethodTask03 {
//	3. 이름을 n번 println()으로 출력하는 메소드
	
	void printName(String name, int n){
	    for (int i = 0; i < n; i++) {	
	    	System.out.println(name);
	    }
	}
	public static void main(String[] args) {
		MethodTask03 m = new MethodTask03();
		System.out.println(m);
		m.printName("한동석", 10);
	}
}
