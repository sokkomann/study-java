package thread.test;

public class ThreadTest {
	public static void main(String[] args) {
//		Thread1 thread1 = new Thread1("♥");
//		Thread1 thread2 = new Thread1("★");
		
//		thread1.run();		// run으로 바로가면 그냥 단일쓰레드
//		thread2.run();

//		thread1.start();	// start는 Thread(Thread1 부모)의 메소드
//		thread2.start();	// 이 메소드로 run에 접근 이제야 멀티쓰레드
		
		Runnable resource1 = new Thread2();	// 업캐스팅
		Runnable resource2 = new Thread2();
		
		Thread thread3 = new Thread(resource1, "?");
		Thread thread4 = new Thread(resource2, "!");
		
		thread3.start();
		thread4.start();
	}
}
