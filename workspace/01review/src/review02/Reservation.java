package review02;

public class Reservation {
	Movie[] arMovie;
	int seat;

	public Reservation() {;}
	public Reservation(Movie[] arMovie, int seat) {
		 this.arMovie = arMovie;
		 this.seat = seat;
	}
	void reserve(Movie title) {
		if(title.stock < seat) {
			System.out.println("좌석이 부족합니다.");
		}else {
			title.stock -= seat;
			System.out.println("예매 성공");
			System.out.println("남은좌석: "+title.stock);
		}
		
	}
}
