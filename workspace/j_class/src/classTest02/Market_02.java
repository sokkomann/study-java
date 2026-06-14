package classTest02;

public class Market_02 {
	String name;
	String product;
	int stock;
	double price;
	
	public Market_02() {;}

	public Market_02(String name, String product, int stock, double price) {
		super();
		this.name = name;
		this.product = product;
		this.stock = stock;
		this.price = price;
	}
	
	void sell(Customer_02 customer) {
		customer.money = price * ( 1 - customer.discount * 0.01);
		stock--;
	}
}
