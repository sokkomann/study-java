package classTest02;
//손님이 상품을 마켓에서 구매하면
//그 손님의 할인율에 맞게 잔액이 반영된다.
public class ClassTask09_2 {
	public static void main(String[] args) {
		Market_02 mart01 = new Market_02("이마트","햇반",1,2000);
		Customer_02 customer01 = new Customer_02(55,9.6,10000);
		
		if(mart01.stock > 0) {
			mart01.sell(customer01);
			System.out.println(mart01.price);
			System.out.println(customer01.discount);
			System.out.println(customer01.id);
			System.out.println(mart01.name);
			System.out.println(mart01.stock);
		}else
			System.out.println("재고x");
		
	}
}
