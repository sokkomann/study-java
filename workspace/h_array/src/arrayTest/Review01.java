package arrayTest;

import java.util.Scanner;

public class Review01 {
	public static void main(String[] args) {
//		5개의 정수를 입력받고 배열에 담은 후 최대값과 최소값 출력
//		단, 같은 수는 없다고 가정한다.
		
		int[] arNum = new int[5];
		int max = 0;
		int min = 0;
		String message = "정수 5개를 입력하세요.";
		String example = "예)1 3 5 7 9";
		System.out.println(message);
		System.out.println(example);
		Scanner sc = new Scanner(System.in);	
		
		for (int i = 0; i < arNum.length; i++) {
			arNum[i] = sc.nextInt();
		}
		max = arNum[0];
		min = arNum[0];
													// 웬만하면 i를 0부터 돌리자고 했지만, i를 1부터 돌리는 이유는
		for (int i = 1; i < arNum.length; i++) {	// index0 값을 이미 변수에 저장했기 때문에 굳이.
			if(max < arNum[i]) {
				max = arNum[i];
			}
			if(min > arNum[i]) {
				min = arNum[i];
			}
		}
		System.out.println("최대값: "+max+", 최소값: "+min);
	}
}
