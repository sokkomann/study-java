package abstractTest;

public abstract class Electronics {
	
//	중괄호가 없기 때문에 구현이 안된 메소드 = 추상 메소드 -> 자식 클래스에서 재정의 강제
	public abstract void on();
	
	
//	이 경우는 중괄호가 있기 때문에 구현이 된 메소드 -> 자식 클래스에서 재정의 하고말고는 선택
	public void printProduct() {
		System.out.println("전자제품");
	}
	
	
//	final 이니까 자식 클래스에서 재정의 불가(재정의 하지마)
	public final void sos() {
		System.out.println("긴급 전화 119 연락");
	}
}
