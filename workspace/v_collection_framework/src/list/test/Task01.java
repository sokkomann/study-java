package list.test;

import java.util.ArrayList;

public class Task01 {
	public static void main(String[] args) {
		
		Book book = new Book();
		Library library = new Library();
		
		book.setTitle("종의 기원");
		book.setPrice(19000);
		
		library.addBook(book);
		
		System.out.println(library.findAll());
	}
}
