package controlStatementTest;

public class OperTest {
	public static void main(String[] args) {
//		1 ~ 10까지 중 4까지만 출력한다.
		for (int i = 0; i < 10; i++) {
			System.out.println(i + 1);	// 반복은 4번 (0 1 2 3)
										// 이렇게 위에서 출력을 하고 검사를 하니까 4까지 출력, 4번 반복 
			if(i == 3) {				// 그렇다고 if(i == 4)로 하고 아래에 출력문을 두면 안좋아... 왜? 5번 반복이잖아 > 나중에 헷갈려
				break;			
			}
//			System.out.println(i + 1);	// 여기있으면 출력이 안되지
		}

//		1 ~ 10까지 중 4를 제외하고 출력한다.
		for (int i = 0; i < 10; i++) {
			if(i == 3) {				
				continue;				// 4번째 반복일때 4를 출력하기가 싫네 -> 다음 반복으로 넘어가
			}
			System.out.println(i + 1);	// continue; 밑엔 뭐가 있어야해 없으면 의미없어
		}

	}
}