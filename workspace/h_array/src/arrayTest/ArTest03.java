package arrayTest;

public class ArTest03 {
	public static void main(String[] args) {
		int[] arData = new int[5];			// 저장공간
		arData[0] = 120;					// 저장공간	
		arData[0] = arData[0] + 9;			// 값
		System.out.println(arData[0]);
		System.out.println(arData);			// 주소값
		arData[2] = arData[0] +arData[3];	// 값
		System.out.println(arData[2]);
		System.out.println(arData[5]);		// 오류 -> 5칸의 배열은 index 값 4가 끝
	}
}
