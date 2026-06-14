package exceptionTest;

public class Game {
//  캐릭터 이름을 입력받고,
//  "멍청이", "바보", "똥개"가 포함된 이름에 예외를 발생시켜
//  사용자에게 경고 메세지를 출력해준다.
//  ※ 강제 종료하지 않는다.
  
//  출력 종류 예시
//  종류1: 캐릭터명: 홍길동
//  종류2: 사용할 수 없는 닉네임입니다.
	public void checkNickname(String nickname) throws CharacterName {
		String[] arName = {"멍청이", "바보", "똥개"};
		
		for (int i = 0; i < arName.length; i++) {
			if(nickname.contains(arName[i])) {
				throw new CharacterName();
			}
		}
	}
	
	public static void main(String[] args) {
		Game game = new Game();
//		String nickname = "나는똥개전사";
		String nickname = "전사";
		try {
			game.checkNickname(nickname);
			System.out.println("캐릭터명: " + nickname);
		} catch (CharacterName e) {
			System.out.println("사용할 수 없는 닉네임입니다.");
		}
	}
}			// 아래처럼 하면 비효율적

//	public void characterName(String characterName) {
//		String message = null;
//		if(characterName.contains("바보") || characterName.contains("멍청이") || characterName.contains("똥개")) {
//			try {
//				throw new CharacterName();
//			} catch (CharacterName err) {
//				message = "닉네임에 바보, 멍청이, 똥개는 포함시킬 수 없습니다.";
//				System.out.println(message+"\n입력한 닉네임: "+characterName);
//			}
//		}
//		System.out.println("당신의 캐릭터의 닉네임: "+characterName);
//	}
//	
//	public static void main(String[] args) {
//		new Game().characterName("바보망고");
//		new Game().characterName("망고");
//	}
//}
