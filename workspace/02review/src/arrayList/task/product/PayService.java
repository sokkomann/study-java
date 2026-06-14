package arrayList.task.product;

import java.util.ArrayList;
import java.util.Optional;

public class PayService {
//	결제하기: 총 주문 가격 리턴, 총 가격 저장
	public int pay(Order order) {
		Optional<Integer> optionalTotal = order.getProducts().stream()
				.map((product) -> product.getPrice())
				.reduce((total, price) -> total + price);
		
		int total = optionalTotal.orElse(null);
		Order.totalPrices.add(total);
		
		return total;
	}
	
//	결제 내역: 저장된 총 가격들 목록
	public ArrayList<Integer> getPayList() {
		return new ArrayList<Integer>(Order.totalPrices);
	}
	
//	결제 취소
	public void cancel(Order order) {
		order.setProductState(false);
	}
}
