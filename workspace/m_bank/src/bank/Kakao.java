package bank;

public class Kakao extends Bank{ //Bank 클래스를 상속받음
	@Override
	public int showBalance() { // showBalance메소드를 재정의
//		잔액 조회시, 재산 반토막 
		this.setMoney(this.getMoney() / 2);
		return super.showBalance();
	}
}
