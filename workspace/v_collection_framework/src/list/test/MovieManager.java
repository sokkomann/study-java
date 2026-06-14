package list.test;

import java.util.ArrayList;

public class MovieManager {
	public static ArrayList<Movie> movies = new ArrayList<Movie>();
	
	public void addMovie(Movie movie) {
		MovieManager.movies.add(movie);
	}
	
	public void printAllMovies() {
		for (int i = 0; i < movies.size(); i++) {
			System.out.println(movies.get(i));
		}
	}
	
	public boolean findMovie(String title) {
		for (int i = 0; i < MovieManager.movies.size(); i++) {
			if(MovieManager.movies.get(i).getTitle().equals(title)) {
				System.out.println("결과: "+movies.get(i).getTitle());
				return true;
			}
		}
		System.out.println("그런영화 없음");
		return false;
	}
	
	public String getTopRatingMovie() {
		String best = MovieManager.movies.get(0).getTitle();
		double bestRating = MovieManager.movies.get(0).getRating();
        for (int i = 0; i < MovieManager.movies.size(); i++) {
			if(bestRating < MovieManager.movies.get(i).getRating()) {
				bestRating = MovieManager.movies.get(i).getRating();
				best = MovieManager.movies.get(i).getTitle();
			}
		}
        
        System.out.print("최고 평점: "+bestRating+" 영화: ");
        return best;
        
	}
}
