package objectTest;

public class EqualsTest {
	public static void main(String[] args) {
		Customer customer = new Customer(1, "한동석");
	    boolean isSame = customer.equals(new Customer(1, "한동석"));
	      
	    System.out.println(isSame);
		
//		String equals 가 아닌 Object 의 equals 는 주소값 비교임
//		실제로 매개변수가 같아도 new 를 할때마다 다른 주소값이 부여되기 때문에 다른값이 나옴. ex)도서관 출입증 입장할때마다
//		그래서 둘이 다른거야. -> 이러면 현실에서 곤란한 경우가 생길 수 있으니까 우리는 equals 를 재정의 할거야. -> 같은 사람으로 인식하도록. 이 경우 id 가 같으면 같은사람이겠지.
//		Customer 클래스에서 equals() 를 재정의 해주면 8번 line 이 true 로 나온다.
//	    약속에 5. 항상 equals() 재정의를 포함한다.			
//	    집가서 줌 다시보기
//	    equals() 재정의 단축키 - Alt + Shift + s -> h
	}
}
