package randomTest;

import java.util.Random;

public class RandomTest {
	public static void main(String[] args) {
		Random random = new Random();
		String str = "abcdefghizklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";
	    String code = "";
	    
//	    0 ~ 9 중 1개의 난수 발생
	    int example = random.nextInt(10);
	    System.out.println(example);
	    
	    System.out.println(random.nextInt(10));
	    
	      
	    for (int i = 0; i < 10; i++) {
	    	code += str.charAt(random.nextInt(str.length())); 
	    }	// random.nextInt(str.length()) 는 str길이를 x로 볼때 0부터 x-1까지 나오는 난수
	      	// 그리고 문자열인 code 저장공간에 문자를 집어넣음
	    System.out.println(code);
   }
}
