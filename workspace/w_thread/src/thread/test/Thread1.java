package thread.test;

public class Thread1 extends Thread {
	private String data;
	
	public Thread1() {;}

	public Thread1(String data) {
		super();
		this.data = data;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	@Override
	public String toString() {
		return "Thread1 [data=" + data + "]";
	}
	
	@Override
	public void run() {
//  run메소드 안에 쓰는 소스코드들을 자원이라고 한다. 그 자원은 실행할 코드 = 스레드가 접근해서 실행할 코드
//	단순하게 run 은 자원. 스레드는 자원에 접근함
		for (int i = 0; i < 10; i++) {
			System.out.println(data);
			try {sleep(1000);} catch (InterruptedException e) {;}
		}				
	}
}
