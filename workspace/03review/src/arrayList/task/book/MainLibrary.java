package arrayList.task.book;

import java.util.stream.IntStream;

import arrayList.task.DBConnecter;

//다음 기능 구현:
//1. ArrayList<Book>을 만들어 책 3권 추가
//2. 모든 책 정보 출력
//3. 특정 저자의 책 찾기 (메서드로 구현)
//4. 가장 오래된 책 찾기
//5. 제목으로 책 삭제하기
public class MainLibrary {
	public static void main(String[] args) {
		Library librarySongpa = new Library();
		
		Book book1 = new Book(1,"수능특강",2018);
		librarySongpa.addBook(book1);
		
		librarySongpa.addBook(new Book(2,"수능완성",2017));
		librarySongpa.addBook(new Book(3,"수학의 정석",2002));
		
//		System.out.println(DBConnecter.books);
		
		System.out.println(librarySongpa.allBook());
		
		int year = librarySongpa.getYearByTitle("수능특강");
		if(year != -1) {
		    System.out.println("출판년도: " + year);
		}
		
		String result = librarySongpa.getOldestBook();
		System.out.println(result);
		
		librarySongpa.removeBook("수능완성");
		
		System.out.println(DBConnecter.books);
		
	}
}
