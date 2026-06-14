package methodTest;

import java.util.Scanner;

public class MethodTask10 {
//	주문한 상품의 개수와 개별 가격, 할인 쿠폰으로 총 주문 가격을 구하는 메소드
//	단, 할인 쿠폰은 여러 개 받을 수 있으며, 순차 적용하여 총 가격이 0이 되지 않도록 적용한다.
//	pay(3, 3000, new int[]{3000, 4000, 5000}) == 2000
	
	int pay(int num, int price, int[] coupon) {
		int total = num * price;
		for (int i = 0; i < coupon.length; i++) {		
//			if(total - coupon[i] <= 0) {
//				break;
//			}
//			else {
//				total -= coupon[i];
//			}
			if(total - coupon[i] > 0) {
				total -= coupon[i];
			}
		}
		return total;
	}
	
	public static void main(String[] args) {
		MethodTask10 mm = new MethodTask10();
		Scanner sc = new Scanner(System.in);
		System.out.println("물건의 개수, 가격을 차례로 입력하세요.");
		int num = sc.nextInt();
		int price = sc.nextInt();
		int numPrice = num * price;
		int sumCoupon = 0;

		System.out.print("쿠폰의 개수를 입력하세요. ");
		int numCoupon = sc.nextInt();
		int[] coupon = new int[numCoupon];
		
		for (int i = 0; i < coupon.length; i++) {
			System.out.print("쿠폰의 할인가격을 개수만큼 입력하세요. ");
			coupon[i] = sc.nextInt();
			sumCoupon += coupon[i];
			if(numPrice <= sumCoupon) {
				System.out.println("최종가격은 0원이 넘어야합니다. 쿠폰은 "+(i)+"개만 적용합니다.");
				numPrice -= sumCoupon;
				break;
			}
		}
		int result = mm.pay(num, price, coupon);
		System.out.println(result+"원");
	}
}
