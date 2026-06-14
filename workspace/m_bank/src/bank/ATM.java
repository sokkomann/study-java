package bank;

import java.util.Random;	
import java.util.Scanner;

public class ATM {
//	화면
	public static void main(String[] args) {
//		3개은행 고객들을 담을저장소
//		첫째행: 신한은행고객
//		둘째행: 국민은행고객
//		셋째행: 카뱅고객
//		은행별로 최대고객은 100명
		Bank[][] arrBank = new Bank[3][100]; // 자료형 타입은 Bank, arrBank 라는 저장공간에 3행100열 의 2차원배열 초기화
//		은행 수만큼 칸을 만들어서 배열선언
//		가입할 고객 수를 담아놓을 배열이다.
		int[] arCount = new int[arrBank.length]; // 정수형 배열 초기화. 길이는 arrBank.length = 3
		
		String[] arBankName = { "신한은행", "국민은행", "카카오뱅크" }; // 

		String message = "1. 신한은행\n2. 국민은행\n3. 카카오뱅크\n4. 나가기";
		String menu = "1. 계좌개설\n2. 입금하기\n3. 출금하기\n4. 잔액조회\n5. 계좌번호 찾기\n6. 은행 선택 메뉴로 돌아가기";
		Scanner sc = new Scanner(System.in);	// 스캐너준비

		int bankNumber = 0, choice = 0, myBankNumber = 0;
		String account = null, password = null, phone = null, name = null;
		Bank user = null;	
		int money = 0, withdrawMoney = 0, temp = 0;
		Random random = new Random();	// 랜덤사용 준비
		int passwordCheck = 0, phoneCheck = 0;

		String accountMessage = "계좌번호: ";
		String nameMessage = "예금주: ";
		String passwordMessage = "비밀번호(4자리): ";
		String phoneMessage = "핸드폰번호(- 제외): ";
		String depositMessage = "입금액: ";
		String withdrawMessage = "출금액: ";
		String errorMessage = "다시 시도해주세요.";
		String loginFailMessage = "계좌번호 혹은 비밀번호를 다시 확인해주세요.";
		
		while(true) {
			System.out.println(message);// 어디은행인지 선택
			bankNumber = sc.nextInt();	// 화면에서 13번을 보고 숫자입력
			
			if(bankNumber == 4) {
				break;	// 4누르면 반복문 종료(나가기)
			}
			
			bankNumber--;	// 1을 뺀이유는 index로 활용하기위해
			
			while(true) {
				System.out.println(menu);	// 화면에서 14번보고 입력
				choice = sc.nextInt();
				
				if(choice == 6) {	 
					break;	// 6누르면 while문 종료
				}
				
				switch(choice) {	// 1누르면
				case 1: // 계좌 개설
					
//					규칙성이 없는 객체들을 배열에 담아서 규칙성을 부여한다.
//					0:신한은행 1:국민은행 2:카뱅
//					업캐스팅
					Bank[] arBank = {new Shinhan(), new Kookmin(), new Kakao()};
//					아까 인덱스 활용가능

					while(true) {
						account = String.valueOf(random.nextInt(900000) + 100000); // 랜덤번호 문자열로 100,000 ~ 999,999
						
//								  맨 앞에 은행 고유 번호를 붙여줌
						account = bankNumber + account; // 길이7 문자열 account에 저장, 문자열+정수=문자열 -> 7자리 랜덤계좌번호
						if(Bank.checkAccount(arrBank, arCount, account) == null) {	
//							생성된 계좌번호가 중복이 없다면 while문 탈출
							break;	
						}
					}
					
					System.out.println(nameMessage);
					name = sc.next();	// 예금주 입력
					
					while(true) {
						System.out.println(passwordMessage);	
						password = sc.next(); //비밀번호 입력
						passwordCheck = 0; 
						
						if(password.length() == 4) {	// 비밀번호 4자리인지검사
							for (int i = 0; i < password.length(); i++) {
//								각각의 문자가 정수인지 검사한다(아스키코드)
								char c = password.charAt(i);
								if(c >= 48 && c <= 57) {
									passwordCheck++;	
								}
							}
						}
						
						if(passwordCheck == 4) {
							break;
						}
					}
					
					while(true) {
						System.out.println(phoneMessage);
						phone = sc.next(); // 핸드폰번호입력
						phoneCheck = 0;
						
						phone = phone.replaceAll("-", "");
						
						if(phone.length() == 11) {//폰번호 11자리인지검사
//							11번반복
							for (int i = 0; i < phone.length(); i++) {
//								다 숫자인지검사
								char c = phone.charAt(i);
								if(c >= 48 && c <= 57) {
									phoneCheck++;
								}
							}
//							번호가 정상적이면
							if(phoneCheck == 11) {
//								중복검사를 진행
								if(Bank.checkPhone(arrBank, arCount, phone) == null) {
									break;	
								}
							}
						}
					}
//					핸드폰까지 정상적으로 입력했다면 
					
//					은행고유번호 사용-> 새로운 고객 객체를 user에 담는다.
					user = arBank[bankNumber]; // 처음에 입력한 값-1 = index번호
					
//					사용자가 작성한 정보를 회원객체에 담아준다.
					user.setAccount(account); 
					user.setName(name);	
					user.setPassword(password);
					user.setPhone(phone);
					
//					사용자가 선택한 은행 arrBank
					arrBank[bankNumber][arCount[bankNumber]++] = user; // 값을 담음
					System.out.println(arrBank[bankNumber][arCount[bankNumber]++]);
					// 신한 첫고객이면 [0][1]
					System.out.println(arBankName[bankNumber] + " 가입을 진심으로 환영합니다.");
					System.out.println("고객님의 소중한 계좌번호: " + account); // 랜덤계좌 출력
					break;	// 처음반복으로 돌아가
				case 2: // 입금 하기
					System.out.println(accountMessage);
					account = sc.next();
					
					System.out.println(passwordMessage);
					password = sc.next();
					
//					로그인 되면
					user = Bank.login(arrBank, arCount, account, password);
					
//					로그인 성공시
					if(user != null) {
//						계좌번호에서 가장 첫번째 문자는 은행번호임
//						
						myBankNumber = user.getAccount().charAt(0) - 48;
						if(myBankNumber == bankNumber) {
//							계좌를 개설한 은행과 현재 입장한 은행이 같다면,
//							입금 진행
							System.out.println(depositMessage);
							money = sc.nextInt();
							
							if(money > 0) {
								user.deposit(money);
								System.out.println("현재 잔액: " + user.getMoney() + "원");
							}else {
								System.out.println(errorMessage);
							}
						}else {
							System.out.println(arBankName[myBankNumber] + " 은행에서만 입금 서비스를 이용하실 수 있습니다.");
						}
						
//						현 로직에서 instanceof를 통해 고객의 은행사를 구분하는 것은 무리가 있다.
//						그래서 계좌번호 맨 앞 숫자로 검사하는 것이 낫다.
//						if(bankNumber == 0) {
//							if(user instanceof Shinhan) {
//								System.out.println(depositMessage);
//								money = sc.nextInt();
//								
//								user.deposit(money);
//							}
//						}else if(bankNumber == 1) {
//							if(user instanceof Kookmin) {
//								System.out.println(depositMessage);
//								money = sc.nextInt();
//								
//								user.deposit(money);
//							}
//						}else if(bankNumber == 2) {
//							if(user instanceof Kakao) {
//								System.out.println(depositMessage);
//								money = sc.nextInt();
//								
//								user.deposit(money);
//							}
//						}
					} else {	// 유저가 null일때
						System.out.println(loginFailMessage);
					}
					break;
				case 3: // 출금 하기
					System.out.println(accountMessage);
					account = sc.next();
					
					System.out.println(passwordMessage);
					password = sc.next();
					
					user = Bank.login(arrBank, arCount, account, password);
					
					if(user != null) {
						System.out.println(withdrawMessage);
						withdrawMoney = sc.nextInt();
						
//						국민은행 고객이면, 수수료 포함한 금액으로 계산한다.
						temp = user instanceof Kookmin ? (int) (withdrawMoney * 1.5) : withdrawMoney;
						
						if(withdrawMoney > 0) {
//							출금할 금액과 내 금액을 비교
//							user.getMoney() : 갖고있는돈
//							temp : 출금할돈 
							if(temp <= user.getMoney()) {
//								출금 가능
								user.withdraw(withdrawMoney);
								System.out.println("현재 잔액: " + user.getMoney() + "원");
								
							}else {
								System.out.println(errorMessage);
							}
							
						}else {
							System.out.println(errorMessage);
						}
					} else {
						System.out.println(loginFailMessage);
					}
					break;
				case 4: // 잔액 조회
					System.out.println(accountMessage);
					account = sc.next();
					
					System.out.println(passwordMessage);
					password = sc.next();
					
					user = Bank.login(arrBank, arCount, account, password);
					if(user != null) {
						System.out.println("현재 잔액: " + user.showBalance() + "원");
					}
					break;
				case 5: // 계좌번호 찾기
					System.out.println(phoneMessage);
					phone = sc.next();
					
					System.out.println(passwordMessage);
					password = sc.next();
					
					user = Bank.checkPhone(arrBank, arCount, phone);
					if(user != null) {
//						핸드폰번호가 유효하면
						if(user.getPassword().equals(password)) {
//							비밀번호를검사
							while(true) {
								account = String.valueOf(random.nextInt(900000) + 100000);
								account = bankNumber + account;
								if(Bank.checkAccount(arrBank, arCount, account) == null) {
									break;
								}
							}
						}
						
						
						user.setAccount(account);
						System.out.println("고객님의 소중한 계좌번호: " + account);
					}else {
						System.out.println(errorMessage);
						
					}
					break;
					
					default:
						System.out.println(errorMessage);
						break;
				}
				
			}
		}
	}
}


