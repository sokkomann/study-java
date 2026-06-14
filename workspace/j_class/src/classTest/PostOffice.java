package classTest;

public class PostOffice {
	String user;
	String getUser;
	int pricePerBox;
	int postAmount;
	int totalPrice;
	Box[] box;
	
	public PostOffice() {;}

	public PostOffice(String user, String getUser, int postAmount, Box[] box) {
		this.user = user;
		this.getUser = getUser;
		this.postAmount = postAmount;
		this.box = box;
	}
	
	void postService(Box[] box) {
		for (int i = 0; i < box.length; i++) {
			if(box[i].boxKg >= 10) {
				pricePerBox = 20000;
				totalPrice += pricePerBox;
			}else if(box[i].boxKg >= 5) {
				pricePerBox = 10000;
				totalPrice += pricePerBox;
			}else if(box[i].boxKg > 0) {			
				pricePerBox = 5000;
				totalPrice += pricePerBox;
			}		
		}
	}
}
