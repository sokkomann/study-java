package list.test;

import java.util.Objects;

public class Book {
//	도서(Book) 정보를 담는 클래스 만들기
//	필드
//	String title — 책 제목 (중복 없음)
//	int price — 가격
//	생성자 2개
//	Getter/Setter
//	toString() 오버라이드
//	equals()는 title만 같으면 같은 객체로 취급
	
	private String title;
	private int price;
	
	public Book() {;}

	public Book(String title, int price) {
		super();
		this.title = title;
		this.price = price;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Book [title=" + title + ", price=" + price + "]";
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
		return Objects.equals(title, other.title);
	}
}
