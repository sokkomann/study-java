package arrayList.task.book;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import arrayList.task.DBConnecter;

public class Library {
	
	public void addBook(Book b) {
		DBConnecter.books.add(new Book(b));
	}
	
	public List<Book> allBook() {
		ArrayList<Book> showBooks = new ArrayList<>();	//DBConnecter.books 안에 있는 Book 객체들을 하나씩 꺼내서 그걸 book 이라는 변수에 담아라
		for (Book book : DBConnecter.books) {			//향상된 for 문은 반복 중 삭제, 추가 불가
			showBooks.add(new Book(book));				//외부에서 showBooks를 변경하면 원본까지 변경되는 상황을 방지하기 위해 새로 만든다.
		}
		return showBooks;
	}
	
	public int getYearByTitle(String title) {
		for(Book book : DBConnecter.books) {
			if(title.equals(book.getTitle())) {
				return book.getYear();
			}
		}
		return -1;
	}
	public String getOldestBook() {
		if(DBConnecter.books.isEmpty()) {
            return "책이 없습니다";
        }
		Book oldest = DBConnecter.books.get(0);
		for(Book book : DBConnecter.books) {
			if(book.getYear() < oldest.getYear()) {
				oldest = book;
			}
		}
		return oldest.getTitle();
	}
	public void removeBook(String title) {
		for (int i = 0; i < DBConnecter.books.size(); i++) {
			if(title.equals(DBConnecter.books.get(i).getTitle())) {
				DBConnecter.books.remove(i);
				System.out.println(title+" 을 저장소에서 삭제 했습니다.");
				break;
			}
		}
	}
}
