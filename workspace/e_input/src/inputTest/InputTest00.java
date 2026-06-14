package inputTest;

import java.util.Scanner;

public class InputTest00 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int[] arData = new int[5];
		System.out.println("정수 입력");
		
//		while(true) {
			for (int i = 0; i < arData.length; i++) {
				arData[i] = sc.nextInt();
				System.out.print(arData[i]+" ");
			}
			
//		}
	}
}
