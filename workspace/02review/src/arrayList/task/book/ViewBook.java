package arrayList.task.book;

import java.util.ArrayList;

public class ViewBook {
	public static void main(String[] args) {
		ArrayList<Book> books = new ArrayList<Book>();
		BookService bookService = new BookService();
		
		bookService.addBook(new Book(1, "종의 기원", 21900));
		bookService.addBook(new Book(2,"반지의 제왕", 29000));
		
		System.out.println(books);
	}
}
