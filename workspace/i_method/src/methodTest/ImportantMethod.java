package methodTest;

public class ImportantMethod {
//	void change(int data) {	// 이렇게 하면 10으로 바뀔까? no
//		data = 10;			// 이거를 이해해야 주소를 이해할수있어
//	}
	void change(int[] data) {
		data[0] = 10;
	}
	public static void main(String[] args) {
		
		ImportantMethod m = new ImportantMethod();

//		int data = 20;
//		m.change(data);		
//		System.out.println(data);	
		int[] data = {20};		
		System.out.println(data); // 주소값이 담겨있어
		m.change(data);
		System.out.println(data[0]);
		
	}
}
