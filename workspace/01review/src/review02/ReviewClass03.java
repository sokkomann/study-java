package review02;
//	예매할 영화 제목 입력: 아바타2
//	예매할 좌석 수 입력: 2
//	총 가격: 30000원 / 남은 좌석: 3
//
//	예매할 영화 제목 입력: 범죄도시3
//	예매할 좌석 수 입력: 4
//	좌석 부족

public class ReviewClass03 {
	public static void main(String[] args) {
		Movie[] arMovie = {
				new Movie("아바타2",15000,5),
				new Movie("범죄도시3",13000,3),
				new Movie("인사이드아웃2",14000,4)
	    };
		Reservation user1 = new Reservation(arMovie, 2);
		Reservation user2 = new Reservation(arMovie, 5);
		user1.reserve(arMovie[0]);
		user2.reserve(arMovie[1]);
	}	
}	
