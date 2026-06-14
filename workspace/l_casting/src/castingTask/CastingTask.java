package castingTask;

public class CastingTask {
//	아래의 getService 메소드로 1개의 영상을 전달받은 뒤
//	Aniamtion과 Film일 경우에만 각 서비스를 사용한다.
//	반드시 up casting과 down casting을 활용한다.
//	Film, Aniamtion, Drama 중 어떤 영상이 들어올지는 알 수 없다.
	
	public void getService(Netflix netflix) {
		if(netflix instanceof Animation) {
			Animation anima = (Animation) netflix;
			anima.printSubtitle();
		}else if(netflix instanceof Film) {
			Film film = (Film) netflix;
			film.Shake();
		}
		else {
			System.out.println("지원되지않습니다.");
		}
	}
	
	public static void main(String[] args) {
		CastingTask castingTask = new CastingTask();
		
		Netflix[] netflix = {
			new Film(),
			new Animation(),
			new Drama()
		};
		for (int i = 0; i < netflix.length; i++) {

			castingTask.getService(netflix[i]);
		}
	}
}
