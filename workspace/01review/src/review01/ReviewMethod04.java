package review01;

import java.util.Scanner;

public class ReviewMethod04 {
//	정수 n을 입력받아 n이 소수(prime number)인지 판별하여 boolean 값으로 리턴하는 메소드를 작성하시오.
//	예) n = 7 → true
											
	boolean prime(int num) {
		if (num < 2) return false;

        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
	}
	
	public static void main(String[] args) {
		ReviewMethod04 m = new ReviewMethod04();
		Scanner sc = new Scanner(System.in);
		System.out.println("입력한 정수가 소수인지 확인합니다. 정수를 입력하세요.");
		
		int num = sc.nextInt();
		boolean result = false;
		result = m.prime(num);
		System.out.println(result);
	}
}
