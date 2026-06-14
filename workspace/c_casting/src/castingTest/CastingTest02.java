package castingTest;

public class CastingTest02 {
	public static void main(String[] args) {
		System.out.println("" + 3 + 8);
//		문자열""과 숫자3 = 문자열3 (첫번째 덧셈) (좌에서 우로) --> 연결
//		문자열3과 숫자8 = 문자열38 (두번째 덧셈) --> 연결
		
//		위의 결과가 11이 나오도록 수정한다, 결과는 문자열이어야 한다.
		System.out.println(3 + 8 + "");
//		순서는 좌에서 우로
		System.out.println("" + (3+8));
		
//		문자열 "1 + 3 = 4" 을 출력 
//		위 문자열에서 4를 정수형 변수에 담고 사용한다.
		int num = 4;
		String data = "1 + 3 = ";
		String result = data + num;			// 여기서 4는 문자열이 됨
		String resultFault = num + data;	// 여기서 4는 정수
				
		System.out.println(result);
		System.out.println(resultFault); // 좌에서 우로 니까 data + num 이 맞음
		// "1 + 3 =" --> 문자열, + --> 연결, 
	}
}
