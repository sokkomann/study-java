package list.test;

import java.util.ArrayList;
import java.util.List;

public class Library {
//	기능을 담당하는 클래스
//	책 추가
//	책 삭제
//	가격이 평균보다 비싼지 확인
//	전체 조회
//	제목으로 가격 조회
	public void addBook(Book book) {
		DataBaseConnecter.books.add(book);
	}
	
	public void removeBook(String title) {
		for (int i = 0; i < DataBaseConnecter.books.size(); i++) {
			if(DataBaseConnecter.books.get(i).equals(title)) {
				DataBaseConnecter.books.remove(i);
			}
		}
	}
	
	public boolean checkPrice(int price) {
		double total = 0;
		double average;
		for (int i = 0; i < DataBaseConnecter.books.size(); i++) {
			total += DataBaseConnecter.books.get(i).getPrice();
		}
		average = total / DataBaseConnecter.books.size();
		return price > average;
	}
	
	public List<Book> findAll(){
		return DataBaseConnecter.books;
	}
	
	public int findPriceByTitle(String title) {
		for (int i = 0; i < DataBaseConnecter.books.size(); i++) {
			if(DataBaseConnecter.books.get(i).equals(title)) {
				return DataBaseConnecter.books.get(i).getPrice();
			}
		}
		return -1;
	}
	
}










