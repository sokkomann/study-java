package methodTest;

public class MethodTask11_2 {
//	문자열과 문자를 입력받고 문자가 몇개 있는지 구하기
//	입력 예) banana, a
//	출력 예) 3
	
	void getCount(String data,char findData) {
		int count = 0;
		String[] arData = null;
		for (int i = 0; i < data.length(); i++) {
			if(data.charAt(i) == findData) {
				count++;
			}
		}
		System.out.println(count);
	}
	public static void main(String[] args) {
		MethodTask11_2 m = new MethodTask11_2();
		m.getCount("banana", 'a');
	}
}
