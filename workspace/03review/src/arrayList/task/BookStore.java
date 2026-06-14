package arrayList.task;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;

import arrayList.task.book.Book;

public class BookStore {
	// 📝 1-1. 책 추가
	public void save(Book book) {
		DBConnecter.books.add(new Book(book));
	}
	
	// 📝 1-2. 제목으로 책 찾기
	public Book findByTitle(String title) {
		Book book = null;
		for (int i = 0; i < DBConnecter.books.size(); i++) {
			if(title.equals(DBConnecter.books.get(i).getTitle())) {
				book = DBConnecter.books.get(i);
				return book;
			}
		}
		return book;
	}
	
	// 📝 1-3. 연도로 책 전체 조회
	public List<Book> findByYear(int year) {
		ArrayList<Book> books2 = new ArrayList<Book>();
		for (int i = 0; i < DBConnecter.books.size(); i++) {
			if(year == DBConnecter.books.get(i).getYear()) {
				books2.add(new Book(DBConnecter.books.get(i)));
			}
		}
		return books2;
	}
	
	// 📝 1-4. 제목으로 책 삭제
	public void deleteByTitle(String title) {
		for (int i = 0; i < DBConnecter.books.size(); i++) {
			if(title.equals(DBConnecter.books.get(i).getTitle())) {
				DBConnecter.books.remove(i);
			}
		}
	}
}
