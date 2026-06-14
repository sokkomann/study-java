package lambdaTask01;

public class LambdaTask01 {
//	package는 lambdaTask로 선언한다.
//	   
//	   PrintName 인터페이스 선언
//	   String getFullName(String, String) 추상 메소드 선언
//	   - 성과 이름을 전달받는다.
//
//	   PrintNameTest 클래스 선언
//	   void printFullName(PrintName, String, String) 메소드 선언
//	   - 외부에서 구현된 PrintName을 전달받은 뒤 전체 이름을 출력
//
//	   main 메소드에서 printFullName()을 사용하여 테스트 진행
	void printFullName(PrintName fullName, String lastName, String firstName) {
		System.out.println(fullName.getFullNames(lastName, firstName));
	}
	
	
	public static void main(String[] args) {
//		PrintName printName = new PrintName() {
//		
//			@Override
//			public String getFullNames(String lastName, String firstName) {
//				System.out.println("이름을 출력해보자");
//				return lastName + firstName;
//			}
//		};
//		String fullName = printName.getFullNames("김", "민중");
//		System.out.println(fullName);
		
		
		VoidPrintName voidName = new VoidPrintName() {
			@Override
			public void getFullnames(String lastName, String firstName) {
			}
		};
		LambdaTask01 lambdaTask = new LambdaTask01();
		
//		lambdaTask.printFullName(null, null, null);
//		printNameTest.printFullName((f, l) -> l + f, "동석", "한");
		
		PrintName printName01 = (myLast, myFirst) -> {System.out.println("성과 이름으로 풀네임 출력해보자"); return myLast + myFirst ;};
		PrintName nameWhat = (yourLast,yourFirst) -> yourLast + yourFirst;
		
		String result = printName01.getFullNames("김", "민중");
		String result02 = nameWhat.getFullNames("이", "다빈");
		
		
		System.out.println(result);
		
		System.out.println("니이름은"+result02);
	}
}
