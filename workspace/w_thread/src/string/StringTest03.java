package string;

public class StringTest03 {
	public static void main(String[] args) {
		StringBuilder stringBuilder = new StringBuilder();
		
		stringBuilder.append("이름: ");
		stringBuilder.append("한동석");
		
		System.out.println(stringBuilder.toString());
		
		for (int i = 0; i < 1000; i++) {
			stringBuilder.append(i+1);
		}
		System.out.println(stringBuilder.toString());
	}
}
