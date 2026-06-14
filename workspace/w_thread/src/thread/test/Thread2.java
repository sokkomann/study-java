package thread.test;

public class Thread2 implements Runnable {

	@Override
	public void run() {
		for (int i = 0; i < 10; i++) {
			System.out.println(Thread.currentThread().getName()); 	// currentThread()는 자원에 접근한 객체를 말함
			try {Thread.sleep(1000);} catch (InterruptedException e) {;}
		}
		
	}

}
