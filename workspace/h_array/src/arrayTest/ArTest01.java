package arrayTest;

public class ArTest01 {
	public static void main(String[] args) {
		int[] arData = {2, 4, 5, 6, 8};

		System.out.println(arData);			// 대괄호숫자 없이 배열의이름을 출력하면 시작주소값(0번째)이 나옴
		System.out.println(arData[0]);		// 배열에서 index 값이 0인 배열의 값 -> 2
//		System.out.println(arData+2);		// 이거는 자바에서 안돼.
		System.out.println(arData.length);	// 배열의 길이 5가 담겨있기 때문에 5 출력
		
//		for (int i = 0; i < arData.length; i++) {
//			arData[i] = 1;							// 이렇게 배열 값을 변경도 가능
//		}
		
		for(int i=0; i<arData.length; i++) {
			System.out.print(arData[i]+" ");
		}
	}
}
