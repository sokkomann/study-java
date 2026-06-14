package list.test;

import java.util.ArrayList;

public class ArrayListTest03 {
	public static void main(String[] args) {
		ArrayList<String> fruit = new ArrayList<String>();

		fruit.add("사과");
		fruit.add("배");
		fruit.add("망고");
//		전체출력
		for (String item : fruit) {
			System.out.println(item);
		}
		System.out.println(fruit.get(1));
		
		fruit.set(1, "딸기");
		
		fruit.remove(0);
		
		System.out.println(fruit);
		System.out.println(fruit.size());
		
//		String[] ex = {"김","무","김치"};
//		System.out.println(ex);				얘는 주소값이 출력됨		
	}
}
