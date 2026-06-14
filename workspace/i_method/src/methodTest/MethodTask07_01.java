package methodTest;

public class MethodTask07_01 {
//	1 ~ 100을 입력받고 짝수만 리턴하는 메소드
	
	int[] getEven(int[] arData){		// int형 배열 arData 를 매개변수로
		int[] arEven = new int[arData.length / 2];	// 유지보수에 좋은 코드
	    for (int i = 0; i < arEven.length; i++) {
	       arEven[i] = arData[i * 2 + 1];	// arEven[0] = arData[1], arData[1]의 값은 2임.
	    }									
	    return arEven;
	}
	public static void main(String[] args) {
		MethodTask07_01 m = new MethodTask07_01();
		
		int[] arData = new int[100];
		int[] arEven = null;
      
		for (int i = 0; i < arData.length; i++) {
			arData[i] = i + 1;
		}
      
		arEven = m.getEven(arData);
      
		for (int i = 0; i < arEven.length; i++) {
			System.out.println(arEven[i]);
		}
	}
}
