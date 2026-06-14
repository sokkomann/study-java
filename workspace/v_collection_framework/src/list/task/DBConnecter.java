package list.task;

import java.util.ArrayList;

import list.task.food.Food;
import list.task.fruit.Fruit;
import list.task.product.Product;
import list.task.store.Electronic;
import list.task.user.User;

public class DBConnecter {
	private DBConnecter() {;} //static이니까 new 하지말라고 private -> DBConnecter 바로써서 접근. 
							  //이미 메모리올라가있으니까 new 로 올릴필요 x
	public static ArrayList<Fruit> fruits = new ArrayList<Fruit>();
	public static ArrayList<Food> foods = new ArrayList<Food>();
	public static ArrayList<User> users = new ArrayList<User>();
	public static ArrayList<Electronic> electronics = new ArrayList<Electronic>();
	public static ArrayList<Product> products = new ArrayList<Product>();
}