package exceptionTest;

import java.util.Scanner;

//	5개의 문자열을 입력받아 배열에 저장한다.
//	단, stop 을 입력하면 즉시 입력을 중단하고 저장을 종료한다.
//	배열이 가득 찼는데도 계속 입력을 시도하면 "저장은 5개까지만 가능합니다"를 출력한다.
//	if문은 딱 한 번만 사용한다.
//	문자 입력: hello
//	문자 입력: apple
//	문자 입력: stop
//	입력이 종료되었습니다.
//	저장된 데이터: hello apple

public class ExceptionTask02 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String[] arData = new String[5];
		String temp = null;
		String message = "문자를 입력하세요.";
		
	}
}
