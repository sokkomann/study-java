package arrayList.task;

import java.util.ArrayList;

import arrayList.task.book.Book;

public class BookView {
	public static void main(String[] args) {
		ArrayList<Book> books = new ArrayList<Book>();
		BookStore bookStore = new BookStore();
		
		Book book1 = new Book();
		book1.setId(1);
		book1.setTitle("해리포터");
		book1.setYear(2000);
		
		Book book2 = new Book();
		book2.setId(2);
		book2.setTitle("반지의 제왕");
		book2.setYear(1954);

		Book book3 = new Book();
		book3.setId(3);
		book3.setTitle("어린 왕자");
		book3.setYear(1943);

		Book book4 = new Book();
		book4.setId(4);
		book4.setTitle("데미안");
		book4.setYear(1943);

		Book book5 = new Book();
		book5.setId(5);
		book5.setTitle("1984");
		book5.setYear(1943);

		Book book6 = new Book();
		book6.setId(6);
		book6.setTitle("죄와 벌");
		book6.setYear(1866);

		Book book7 = new Book();
		book7.setId(7);
		book7.setTitle("노인과 바다");
		book7.setYear(1952);

		Book book8 = new Book();
		book8.setId(8);
		book8.setTitle("위대한 개츠비");
		book8.setYear(1925);
		
		bookStore.save(book1);
		bookStore.save(book2);
		bookStore.save(book3);
		bookStore.save(book4);
		bookStore.save(book5);
		bookStore.save(book6);
		bookStore.save(book7);
		bookStore.save(book8);
		
		System.out.println(DBConnecter.books);
		
//		System.out.println(bookStore.findByTitle("위대한 개츠비"));
//		System.out.println(bookStore.findByYear(1943));
		
		bookStore.deleteByTitle("노인과 바다");
		
		System.out.println(DBConnecter.books);
	}
}
