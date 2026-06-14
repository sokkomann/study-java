package arrayList.task;

import java.util.ArrayList;

import arrayList.task.book.Book;
import arrayList.task.product.Order;
import arrayList.task.product.Product;
import arrayList.task.student.Student;

public class DBConnecter {
	private DBConnecter() {;}
	
	public static ArrayList<Book> books = new ArrayList<Book>();
	public static ArrayList<Product> products = new ArrayList<Product>();
	public static ArrayList<Order> orders = new ArrayList<Order>();
	public static ArrayList<Student> students = new ArrayList<Student>();
}
