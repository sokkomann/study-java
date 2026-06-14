package bank;

public class Kookmin extends Bank { //Bank 클래스를 상속받음
	@Override //withdraw메소드를 재정의
	public void withdraw(int money) {
//		출금할 금액에서 수수료를 포함함
		money *= 1.5;
//		출금할 금액에서 수수료가 포함된금액을 출금처리한다.
		super.withdraw(money);
	}
}
