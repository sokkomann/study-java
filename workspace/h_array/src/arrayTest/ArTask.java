package arrayTest;

public class ArTask {
	public static void main(String[] args) {
//		1 ~ 10까지 배열에 담고 출력
//		10 ~ 1까지 짝수만 배열에 담고 출력
//		1 ~ 100까지 배열에 담은 후 홀수만 출력
//		1 ~ 100까지 배열에 담은 후 짝수의 합 출력
		
//		001.png ~ 010.png를 배열에 담고 출력
		
//		1. 1 ~ 10까지 배열에 담고 출력
		int[] arData01 = new int[10];
		for (int i = 0; i < arData01.length; i++) {
			arData01[i] = i+1;
			System.out.print(arData01[i]+" ");
		}
		
		System.out.println();
//		2. 10 ~ 1까지 짝수만 배열에 담고 출력
		int[] arData02 = new int[5];
		for (int i = 0; i < arData02.length; i++) {
			arData02[i] = (5-i) * 2;
			System.out.print(arData02[i]+" ");
		}

		System.out.println();
//		3. 1 ~ 100까지 배열에 담은 후 홀수만 출력
		int[] arData03 = new int[100];
		for (int i = 0; i < arData03.length; i++) {
			arData03[i] = i+1;
			if(arData03[i] % 2 == 1) {
				System.out.print(arData03[i]+" ");
			}
		}
		
		System.out.println();
//		4. 1 ~ 100까지 배열에 담은 후 짝수의 합 출력
		int sum = 0;
		int[] arData04 = new int[100];
		
		for (int i = 0; i < arData04.length; i++) {
			arData04[i] = i+1;
			if(arData04[i] % 2 == 0) {
				sum += arData04[i];
			}
		}
		System.out.println(sum);
		
	}
}
