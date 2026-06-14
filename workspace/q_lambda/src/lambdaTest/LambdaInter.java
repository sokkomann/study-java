package lambdaTest;

//먼저 인터페이스를 만들고 위에 @FunctionalInterface 를 써준다.
//그 다음 추상메소드 하나만 선언해줌 -> LambdaTest01로 넘어가

@FunctionalInterface			// 여기 메소드가 한개만 있니
public interface LambdaInter {
//	10의 배수인지 검사하는 메소드를 만들어보자. -> 여기서는 틀만
	public boolean checkMultipleOf10(int number);
//	public boolean checkMultipleOf2(int number);	// 2개가 있으면 안되지 오류
	
	
}
