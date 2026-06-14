package arrayList.task.book;

import java.util.ArrayList;

import arrayList.task.DBConnecter;

public class BookService {
//	책 추가(addBook)id 중복이면 예외 발생 (예외 클래스 직접 만들어 사용)
	
	public void checkId(String Id) {
		
	}
	
	public void addBook(Book book) {
		if(DBConnecter.books.size() < 2) {
			DBConnecter.books.add(new Book(book));
		}else {
			for (int i = 0; i < DBConnecter.books.size(); i++) {
				if(DBConnecter.books.get(i).getId() != book.getId()) {
					DBConnecter.books.add(new Book(book));
				}	
			}
		}
	}
//	책 삭제(removeBook)
	public void removeBook(Book book) {
		for (int i = 0; i < DBConnecter.books.size(); i++) {
			if(book.getId() == DBConnecter.books.get(i).getId()) {
				System.out.println(DBConnecter.books.get(i).getId()+"번 책을 저장소에서 제외 합니다.");
				DBConnecter.books.remove(i);
			}
		}
	}
//	없으면 예외 발생 전체 목록 출력(findAll)
	public ArrayList<Book> findAll(){
		ArrayList<Book> books = new ArrayList<Book>();
		for (int i = 0; i < DBConnecter.books.size(); i++) {
			
		}
		return books;
	}
//	제목으로 검색 → 없으면 null 전체 목록 출력(findAll)
//	Stream API 로 정렬해서 가격 낮은 순
//	제목 순 중 하나로 반환
}
	
