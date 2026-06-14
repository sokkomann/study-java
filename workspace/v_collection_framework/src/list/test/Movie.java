package list.test;

import java.util.Objects;

public class Movie {
	private String title;
	private String genre;
	private double rating;
	
	public Movie() {;}

	public Movie(String title, String genre, double rating) {
		super();
		this.title = title;
		this.genre = genre;
		this.rating = rating;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public double getRating() {
		return rating;
	}

	public void setRating(double rating) {
		this.rating = rating;
	}

	@Override
	public String toString() {
		return "Movie [title=" + title + ", genre=" + genre + ", rating=" + rating + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Movie other = (Movie) obj;
		return Objects.equals(title, other.title);
	}
}
