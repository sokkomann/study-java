package classTest;

//회원마다 여러 종류의 운동을 한다.	-> 배열
//진행한 운동마다 칼로리를 기록한다.	
//이 때, 회원들은 각각 운동한 총 칼로리를 계산할 수 있다.

//회원(User)
//회원번호
//이름
//나이

//운동(Exercise)
//종목명
//칼로리(정수)

public class ClassTask07 {
	public static void main(String[] args) {
		// 화면
		Exercise[] arExercise = {
			new Exercise("스쿼트",100),
			new Exercise("러닝",50),
			new Exercise("풀업",70)
		};
		User mem1 = new User(1, "김민중", 28, arExercise);
		
		System.out.println(mem1.total);
		System.out.println(mem1.id+"번 회원 "+mem1.memberName+" "+mem1.total+"칼로리 소모");
	}
}
