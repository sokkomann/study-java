package lambdaTest;

public class LambdaTest01 {
	public static void main(String[] args) {	// 메인메소드 열어주고 그 밑에 인터페이스 타입으로 객체화 해주고 람다식 문법으로 문장을 작성해줘
												// 리턴값을 변수에 저장해주고 그걸 출력해
		
//		LambdaInter lambdaInter = new LambdaInter() {
//			
//			@Override
//			public boolean checkMultipleOf10(int number) {
//				System.out.println("10의 배수인지 검사하자");
//				System.out.println(number+"는");
//				return number % 10 == 0;
//			}
//		};
		
//		(1)
		LambdaInter lambdaInter01 = (number) -> number % 10 == 0;
		
//		(2)
		LambdaInter lambdaInter02 = (number) -> {System.out.println("10의 배수인지 검사해보자");return number % 10 == 0;};
		
//		(3)
		LambdaInter lambdaInter03 =  number -> number % 10 == 0 ;	
		
//		(4)
		LambdaInter lambdaInter04 = number -> {return number % 10 == 0;};
		
		boolean result = lambdaInter01.checkMultipleOf10(21);
		System.out.println(result);
		boolean result02 = lambdaInter02.checkMultipleOf10(59);
		System.out.println(result02);
	}
}
