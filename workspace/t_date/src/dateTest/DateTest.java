package dateTest;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class DateTest {
	public static void main(String[] args) {
//		기본적으로 알아야할 날짜 타입(Date, Calender)
//		Date: 기본적으로 날짜 계산을 할때 사용되는 클래스이다.
//			  하지만 현재 버전에선 날짜를 조정하거나 활용할때 여러 이유로 사용되지 않음.
		
//		Date date1 = new Date();				// Date 클래스에 접근
//		
//		System.out.println(date1);				// 현재시간이 나온다	12월인데 month가 11로 나오는건 배열이기 때문 (index 12)
//		System.out.println(date1.getDate());	// 날짜가 나옴 9일이면 9  // 줄쳐져 있는거 = deprecated : 이거 안쓰는거 추천할게 라는뜻.ex)나라마다 달력이 달라서..
		
		Calendar cal = Calendar.getInstance();	// Calendar 는 protected 가 붙어있어서 이렇게 new를 써서 생성자를 사용하면 오류가 남. 
		System.out.println(cal);											// -> 내가 이미 생성해놓은 객체로 Calendar 클래스에 접근해 라는 뜻
//		System.out.println(cal.get(Calendar.YEAR));
//		System.out.println(cal.get(Calendar.MONTH));
//		System.out.println(cal.get(Calendar.DATE));
		
		Calendar date = Calendar.getInstance();
		date.set(2035,11, 4);					// 오버로딩 되어있는 set
		System.out.println(date.getTime());
		
//		원하는 형식의 날짜로 변경하기(Date를 String으로)	ex)2025-12-09 -> 12월 9일 		--> 나는 날짜를 출력할 거야. 그래서 출력을 하기 위해 문자열로 변경한것.
//		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy년 MM월 dd일");
//		String format = simpleDateFormat.format(date.getTime());
//		System.out.println(format);
		
		
//		특정 형식의 문자열을 날짜로 변경하는법(String을 Date로) 								--> 나는 날짜로 연산을 할거야. 그니까 문자를 날짜로 변경한것.
		String content = "2025-03-10";
		SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd");
		try {
			simpleDateFormat2.parse(content);		// 39번 line 영역을 잡고 Alt + Shift + z -> 첫번째 선택
		} catch (ParseException e) {				// 37번 line 부터 줌으로 다시 듣기
			// TODO Auto-generated catch block
			e.printStackTrace();
		}  
	}
}
