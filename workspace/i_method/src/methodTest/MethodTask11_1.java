package methodTest;

import java.util.Scanner;

public class MethodTask11_1 {
//	문자열과 문자를 입력받고 문자가 몇개 있는지 구하기
//	입력 예) banana, a
//	출력 예) 3
	int getCount(String data, char findData){
		int count = 0;
		String[] arData = null;
		for (int i = 0; i < data.length(); i++) {
			if(data.charAt(i) == findData) {
				count++;
			}
		}
		return count;
	}

	public static void main(String[] args) {
		MethodTask11_1 m = new MethodTask11_1();
		Scanner sc = new Scanner(System.in);
		System.out.println("문자열을 입력 ");
		
		String data = sc.next();
		
//		int result = m.getCount("banana", 'a');
		int result = m.getCount(data, 'a');
		System.out.println(result);
	}
}
