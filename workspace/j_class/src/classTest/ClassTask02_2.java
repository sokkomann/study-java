package classTest;
//회원의 정보를 저장할 클래스 선언
//아이디, 비밀번호
//저장소에 있는 아이디는 항상 "test"이고 비밀번호는 항상 "1234"이다.

//아이디 중복검사
//전달받은 아이디가 이미 있는 아이디인지 boolean으로 리턴한다.

//로그인
//로그인 성공 혹은 실패에 대한 결과를 boolean으로 리턴한다.

class Member2{
	String id;
	String pw;
	
	public Member2() {;}

	public Member2(String id, String pw) {
		this.id = id;
		this.pw = pw;
	}
	static boolean checkId(String id) {
		return id.equals("test");
	}
	static boolean logIn(String id, String pw) {
		return (id.equals("test") && pw.equals("1234"));
	}
	
	
}
public class ClassTask02_2 {
	public static void main(String[] args) {
		boolean idResult = Member2.checkId("test");
		System.out.println("아이디가 이미 있나요 "+ idResult);
		
		boolean logIn = Member2.logIn("test", "1234");
		System.out.println("로그인 됐나요 "+logIn);
	}
}
