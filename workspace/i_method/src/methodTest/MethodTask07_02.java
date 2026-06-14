package methodTest;

public class MethodTask07_02 {
//	1 ~ 100을 입력받고 짝수만 리턴하는 메소드

	int[] arEven(int[] arData) {
		int[] arEven = new int[50];
		for (int i = 0; i < arEven.length; i++) {
			arEven[i] = arData[i*2+1];
		}
		return arEven;
	}
	
	public static void main(String[] args) {
		MethodTask07_02 m = new MethodTask07_02();
		int[] arData = new int[100];
		int[] arEven = null;
		
		for (int i = 0; i < arData.length; i++) {
			arData[i] = i+1;
		}
		arEven = m.arEven(arData);
		for (int i = 0; i < arEven.length; i++) {
			System.out.print(arEven[i]+" ");
		}
	}
}
