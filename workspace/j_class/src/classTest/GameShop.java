package classTest;

public class GameShop {
	String itemName;
	int itemPrice;
	int itemStock;
	
	public GameShop() {;}
	
	public GameShop(String itemName, int itemPrice, int itemStock) {
		this.itemName = itemName;
		this.itemPrice = itemPrice;
		this.itemStock = itemStock;
	}


	void buyItem(Player nickName) {
		nickName.userMoney -= itemPrice * (1 - (nickName.userDiscount * 0.01));
		itemStock--;
	}
//	단체주문
	void sell(Player[] arNickname) {
	    for (int i = 0; i < arNickname.length; i++) {
	    	arNickname[i].userMoney -= itemPrice * (1 - arNickname[i].userDiscount / 100.0);
	    	itemStock--;
	    }
	}
}
