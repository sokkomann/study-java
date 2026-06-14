package exceptionTest;

//Exception 상속: 컴파일러가 체크(컴파일 오류), try ~ catch문을 강제한다. 즉, 강제 종료 시키면 안된다!
//RuntimeException 상속: 컴파일러가 체크하지 않음. 강제 종료 시켜야한다.

public class BadWordException extends Exception {	// Exception 을 상속받아옴. 그래야 편하지 우리가 다 직접 작성할 수는 없잖아.
//public class BadWordException extends RuntimeException {
	public BadWordException() {;}
	
	public BadWordException(String message) {
		super(message);
	}
}
