package methodTest;

import java.util.Scanner;

public class MethodTask09 {
// 	주문한 상품의 개수와 개별 가격, 할인 쿠폰으로 총 주문 가격을 구하는 메소드
//	pay(3, 3000, 1000) == 8000
	int pay(int num, int price, int coupon) {
		int total = num * price - coupon;
		return total;
	}
	
	public static void main(String[] args) {
		MethodTask09 mm = new MethodTask09();
		String message01 = "원의 상품을 ";
		String message02 = "개 구매하고 ";
		String message03 = "원 할인을 받아 총 ";
		System.out.println("물건의 개수, 가격, 할인된 가격을 차례대로 입력하세요.");
		Scanner sc = new Scanner(System.in);
		int num01 = sc.nextInt();
		int num02 = sc.nextInt();
		int num03 = sc.nextInt();
			
		int result = mm.pay(num01, num02, num03);
		
		System.out.println(num02+message01+num01+message02+num03+message03+result+"원");
	}
}
