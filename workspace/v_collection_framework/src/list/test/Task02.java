package list.test;

public class Task02 {
//	1. 영화 추가
//	2. 전체 영화 목록 출력
//	3. 특정 영화 검색
//	4. 최고 평점 영화 보기
//	5. 평균 평점 보기
//	6. 종료
	public static void main(String[] args) {
		
		MovieManager movieManager = new MovieManager();
		Movie movie1 = new Movie();
		
		movie1.setTitle("반지의 제왕");
		movie1.setGenre("판타지");
		movie1.setRating(10);
		
		Movie movie2 = new Movie("피아니스트", "드라마", 9.9);
		Movie movie3 = new Movie("외계+인", "액션", 6.8);
		
		MovieManager.movies.add(movie1);
		MovieManager.movies.add(movie2);
		MovieManager.movies.add(movie3);
		
		System.out.println(movieManager.findMovie("피아니스트"));
//		System.out.println(MovieManager.movies.get(0));
		
		movieManager.printAllMovies();
		
		System.out.println(movieManager.getTopRatingMovie());
//		System.out.println(MovieManager.movies);
	}
}
