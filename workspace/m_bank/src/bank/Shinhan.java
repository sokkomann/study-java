package bank;

public class Shinhan extends Bank{ //Bank 클래스를 상속받음
	
//	신한은행 고객들은 이 입금서비스로만 이용
	@Override//deposit메소드를 재정의
	public void deposit(int money) { 
		money /= 2;	// 전달한 금액의 절반을 날린다.
		super.deposit(money); // 기존입금서비스에 변경된 금액전달
	}
}
