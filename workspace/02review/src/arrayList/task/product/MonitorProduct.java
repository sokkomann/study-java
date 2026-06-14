package arrayList.task.product;

import java.util.ArrayList;

public class MonitorProduct {
	public static void main(String[] args) {
		Product product1 = new Product(322, "목살", 29000, 10);
		Product product2 = new Product(156, "키친타올", 20900, 20);
		Product product3 = new Product(38, "햇반", 2200, 60);
		Product product4 = new Product(54, "포카칩", 1800, 6);
		Product product5 = new Product(187, "샴푸", 15000, 4);
		Product product6 = new Product(41, "견과류믹스", 9900, 10);
		
		
	}
}
//상품
//번호
//이름
//가격
//재고
//
//주문
//주문 번호
//주문한 상품들
//결제 상태(기본 값: true)
//
//
//결제 서비스
//결제하기: 총 주문 가격 리턴, 총 가격 저장
//결제 내역: 저장된 총 가격들 목록
//결제 취소