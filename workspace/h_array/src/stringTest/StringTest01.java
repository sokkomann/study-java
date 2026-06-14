package stringTest;

public class StringTest01 {
	public static void main(String[] args) {
//		String의 초기값은 ""이 아니라 null이다.
		
//		선언 후 문자열 연결을 사용한다면, ""(빈 문자열)로 초기화한다.
	
//		선언 후 문자열 연결을 사용하지 않으면, null로 초기화한다.
		
//		String data = "";		
//		String data = null;
		
//		data += "안녕하세요";			// 11번으로 초기화하면 안녕하세요, 12번으로 초기화하면 null안녕하세요
//		System.out.println(data);	
//		
//		data = "안녕하세요";			// 11,12번으로 초기화하면 안녕하세요 이런경우 null로 초기화
//		System.out.println(data);
		
		String data = "ABC";
//      
//		System.out.println(data.length());	// 메소드임 data.length() 1.문자열 클래스를 다루니까 2.메소드 뒤엔 소괄호
		System.out.println(data.charAt(0));	// 아래 다 메소드 메소드 이름이 charAt(), length(), indexOf(), ....
//		System.out.println(data.indexOf("Z"));	// 문자가 없으면 -1 출력.
      
//		String data = "CABC";
//		System.out.println(data.indexOf("C"));
//		System.out.println(data.lastIndexOf("C"));	//인덱스넘버를 리턴
//		System.out.println(data.contains("Z"));
//		System.out.println(data.substring(1));	//메소드 안의 숫자의 인덱스부터 리턴 => 인덱스넘버부터 문자열 리턴
//		System.out.println(data.substring(1, 3));
//		System.out.println(data.replace('C', 'Z'));
//		System.out.println(data.replaceAll("C", "Z"));
		
//		문자열값 비교
//		String data1 ="ABC";	// true가 나오게 하려면..? 지금은 그냥 equals 메소드를 쓴다. 로 알고 넘어가자
//		String data2 = new String("ABC");
//		System.out.println(data1 == data2);
//		System.out.println(data1.equals(data2));
		
//		if("바나나".equals("사과")) {
//			System.out.println("같은과일입니다.");
//		}
		
//      구분점으로 문자열 분리
//      String data = "1,2,3,4,5";
//      
//      String[] arData = data.split(","); // 콤마로 분리해서 문자열배열에 담는다.(스플릿 메소드의 기능) 숫자가 아니라 문자열임
//      
//      for (int i = 0; i < arData.length; i++) {
//         System.out.println(arData[i]);
//      }
      
//      String data = "가 나 다 라 마 바 사";
//      String[] arData = data.split(" ");
//      
//      for (int i = 0; i < arData.length; i++) {
//         System.out.println(arData[i]);
//      }
      
//      String url = "www.naver.com/news";
//      String[] arData = url.split("/");
//      String target = arData[arData.length - 1];
//      
//      if(target.equals("news")) {
//	       뉴스 페이지로 이동
//      }

		
	}
}
