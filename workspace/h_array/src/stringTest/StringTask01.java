package stringTest;

public class StringTask01 {
	public static void main(String[] args) {
//     	아래의 주소에서 "/samsung"만 분리하여 출력한다.
//     	www.naver.com/baseball/samsung
		
		String url01 = "www.naver.com/baseball/samsung";
		int targetIndex = url01.lastIndexOf("/");
		System.out.println(targetIndex);
		String target01 = url01.substring(targetIndex);
		System.out.println(target01);
      
// 	   	아래의 주소들을 배열에 담고, 마지막 경로가 samsung인 것만 출력한다.
//     	www.naver.com/baseball/lg
//     	www.naver.com/phone/samsung
//      www.naver.com/baseball/lotte
//      www.naver.com/baseball/kt
//      www.naver.com/baseball/samsung
		
		String[] arData = {
				"www.naver.com/baseball/lg",
				"www.naver.com/phone/samsung",
				"www.naver.com/baseball/lotte",
				"www.naver.com/baseball/kt",
				"www.naver.com/baseball/samsung" };
		
		for (int i = 0; i < arData.length; i++) {
	        String[] arUrl = arData[i].split("/");		// arUrl 배열은 for문 돌때마다 각 방의 값이 바껴
	        String target = arUrl[arUrl.length - 1];
	         
	        if(target.equals("samsung")) {
	        	System.out.println(arData[i]);
	        }
		}

		String[] arExample = {"가나/다","김/가","김밥/라면"};
		String[] arEx = null;
		for (int i = 0; i < arExample.length; i++) {
			arEx = arExample[i].split("/");
			for (int j = 0; j < arEx.length; j++) {
				System.out.println(arEx[j]);
			}
		}
	}
}
