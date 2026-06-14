package arrayTest;

import java.util.Iterator;

public class ArTask_hds {
   public static void main(String[] args) {
//      몇 칸 필요한지가 핵심!!
      
//      1 ~ 10까지 배열에 담고 출력
	   	int[] arData01 = new int[10];
      
	   	for (int i = 0; i < arData01.length; i++) {
	   		arData01[i] = i + 1;
	   	}
      
	   	for (int i = 0; i < arData01.length; i++) {
	   		System.out.print(arData01[i]+" ");
	   	}
	   	System.out.println();
	   	
//	   	10 ~ 1까지 중 홀수만 배열에 담고 출력
	   	int[]arData = new int[5];
	   	for (int i = 0; i < arData.length; i++) {
			arData[i] = (5 - i) * 2 - 1;
		}
	   	for (int i = 0; i < arData.length; i++) {
	   		System.out.print(arData[i]+" ");
		}
	   	System.out.println();
      
//	   	10 ~ 1까지 중 짝수만 배열에 담고 출력
	   	int[] arData02 = new int[5];
      
	   	for (int i = 0; i < arData02.length; i++) {
	   		arData02[i] = (5 - i) * 2;
	   	}
      
	   	for (int i = 0; i < arData02.length; i++) {
	   		System.out.print(arData02[i]+" ");
	   	}
	   	System.out.println();
      
//      1 ~ 100까지 배열에 담은 후 홀수만 출력
	   	int[] arData03 = new int[100];
      
	   	for (int i = 0; i < arData03.length; i++) {
	   		arData03[i] = i + 1;
	   	}
      
	   	for (int i = 0; i < arData03.length; i++) {
	   		if(arData03[i] % 2 == 1) {
	   			System.out.print(arData03[i]+" ");
	   		}
	   	}
	   	System.out.println();
      
//      1 ~ 100까지 배열에 담은 후 짝수의 합 출력
	   	int[] arData04 = new int[100];
	   	int total = 0;
      
	   	for (int i = 0; i < arData04.length; i++) {
	   		arData04[i] = i + 1;
	   	}
      
	   	for (int i = 0; i < arData04.length; i++) {
	   		if(arData04[i] % 2 == 0) {
	   			total += arData04[i];
	   		}
	   	}
      
	   	System.out.println(total);
   	}
}
