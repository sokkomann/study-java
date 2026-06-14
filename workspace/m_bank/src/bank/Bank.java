package bank;

public class Bank {
	private String name;
	private String account;
	private String phone;
	private String password;
	private int money;	// 다른 클래스에서 접	근막는 private 으로 전역변수선언
						// 근데 메소드를 통하면 접근가능함
	public Bank() {		// 기본생성자 
		;
	}

	public Bank(String name, String account, String phone, String password, int money) {
		super();			// 초기화생성자
		this.name = name;
		this.account = account;
		this.phone = phone;
		this.password = password;
		this.money = money;
	}

	public String getName() {	
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAccount() {
		return account;
	}

	public void setAccount(String account) {
		this.account = account;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public int getMoney() {
		return money;
	}

	public void setMoney(int money) {
		this.money = money;
	}

//	계좌번호 중복검사			// final은 내꺼써라
	
//	모든고객의 정보를 전달받으려고 arrBank전달받음(이중배열)
//	가입한 고객의 계좌번호만 가져오면 되기 때문에,
//	은행별로 가입한 고객수를 알아야 한다.(다 가져오면 null.get~~에서 null포인트가 오류)
	public final static Bank checkAccount(Bank[][] arrBank, int[] arCount, String account) {
//		전달받은 계좌주인이 있으면 bank에 담아줌
//		ture, false해도 되는데 checkAccount메소드 활용범위를 넓히기 위해
		Bank bank = null;
//		은행수만큼 반복(3번)	i <      3
		for (int i = 0; i < arrBank.length; i++) {
			int j = 0;

//			i번은행의 고객수만큼 반복한다.
			for (j = 0; j < arCount[i]; j++) {	// 번호가 7자리 문자열이랑 같은지
//				가입된 모든 고객의 계좌번호를 조회해서 전달받은 계좌번호와 같은지 검사
				if (arrBank[i][j].getAccount().equals(account)) { //계좌번호가 일치하는게 있나요 
					bank = arrBank[i][j]; // 그 계좌번호의 주인을 통채로 bank에 담는다
//					어차피 계좌번호는 중복이 없으니까 중복을 찾았다면 더이상 반복은 의미x
//					break로 탈출
					break;
				}
			}
//			만약 위 for문에서 j가 arCount[j]까지 증가 못했으면 break했단거임
//				
			if (j != arCount[i]) { 
				break;	
			}
		}
//		계좌번호를 찾았다면, 그 계좌번호 주인이 리턴됨
		return bank;
	}

//	핸드폰 번호 중복검사
	public final static Bank checkPhone(Bank[][] arrBank, int[] arCount, String phone) {
		Bank bank = null;

		for (int i = 0; i < arrBank.length; i++) {
			int j = 0;

			for (j = 0; j < arCount[i]; j++) { 
				if (arrBank[i][j].getPhone().equals(phone)) {
					bank = arrBank[i][j]; 
					break;	
				}
			}			
			if (j != arCount[i]) {
				break;
			}
		}
		return bank;
	}

//	로그인
//	계좌번호와 비번을 전달받음
	public final static Bank login(Bank[][] arrBank, int[] arCount, String account, String password) {
		
//		계좌번호가 존재한다면, 계좌번호 주인(객체)을 user에 담기고
//		계좌가 없으면 null이 user에 담김
		Bank user = checkAccount(arrBank, arCount, account);
		
		
		if(user != null) {
			if(user.password.equals(password)) {
				return user;
			}
		}
//		로그인 실패시, null을 리턴한다.
		return null;
	}

//	입금
	public void deposit(int money) {
		this.money += money;
	}

//	출금
	public void withdraw(int money) {
		this.money -= money;
	}

//	잔액 조회
	public int showBalance() {
		return money;
	}

}
