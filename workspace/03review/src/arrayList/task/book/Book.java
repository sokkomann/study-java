package arrayList.task.book;

import java.util.Objects;

public class Book {
	private long id;
	private String title;
	private int year;
    
    public Book() {;}
    
    public Book(Book book) {
    	this(book.getId(), book.getTitle(), book.year);
    }
    
	public Book(long id, String title, int year) {
		super();
		this.id = id;
		this.title = title;
		this.year = year;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	@Override
	public String toString() {
		return "Book [id=" + id + ", title=" + title + ", year=" + year + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Book other = (Book) obj;
		return id == other.id;
	}
}
