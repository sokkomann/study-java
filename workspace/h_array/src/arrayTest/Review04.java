package arrayTest;

public class Review04 {
	public static void main(String[] args) {
//		001.png ~ 010.png를 배열에 담고 출력
		String[] arData = new String[10];
      
		for (int i = 0; i < arData.length; i++) {
			arData[i] = i + 1 + ".png";
		}	
      
		for (int i = 0; i < arData.length; i++) {
			switch(arData[i].length()) {
			case 5:
				arData[i] = "00" + arData[i];
				break;
            
			case 6:
				arData[i] = "0" + arData[i];
				break;
			}
		}
      
		for (int i = 0; i < arData.length; i++) {
			System.out.println(arData[i]);
		}
	}
}
