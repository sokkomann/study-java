package review01;

import java.util.Scanner;

public class Review03 {
	public static void main(String[] args) {
//		초 단위 시간을 입력받아 "몇 분 몇 초"인지 계산
//		예) 90초 → 1분 30초
		
		int yourSec = 0;
		int resultMinute = 0;
		int resultSec = 0;
		
		String message = "초 단위 시간을 입력받아 몇 분 몇 초인지 계산합니다. 초를 입력해주세요.";
		String example = "예) 90초 → 1분 30초";
		
		System.out.println(message);
		System.out.println(example);
		
		Scanner sc = new Scanner(System.in);
		
		yourSec = sc.nextInt();
		resultMinute = yourSec / 60;
		resultSec = yourSec % 60; 
		
		System.out.println(yourSec+"초 -> "+resultMinute+"분 "+resultSec+"초");
		
		sc.close();
	}
}
