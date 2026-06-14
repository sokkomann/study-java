package exceptionTest;


//	Exception 을 상속받으면 - 컴파일러가 체크, try ~ catch 문을 강제한다. 즉, 강제종료를 시키면 안된다!!
//	RuntimeException 을 상속받으면 - 컴파일러가 체크하지 않음, 강제종료를 시킨다. try ~ catch 를 쓰지않음 

public class Chatting {
	public void chat(String chat) {
		String message1 = "null";
		if(chat.contains("바보")) {
//			사용자가 비속어를 사용하면 게임을 튕기게 할 것인가?
//			사용자가 비속어를 사용하면 안내 메세지가 나오게 할 것인가?
//			1. 메세지만 나오게
			try {
				throw new BadWordException();
			} catch (BadWordException err) {
				message1 = "착한말해";
				System.out.println(chat+" = 나쁜말\n"+message1);
			}
		}
		
//		2. 프로그램을 종료시킴
//		if(message.contains("바보")) {
//			System.out.println("비속어가 감지되어 프로그램을 종료합니다.");
//			throw new BadWordException("비속어 감지: Chatting.java(20)");
//			
//			
//		}
	}
	
	public static void main(String[] args) {
		new Chatting().chat("바보야");
	}
}
