package set.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

public class SetTest {
	public static void main(String[] args) {
		HashSet<Color> colorSet = new HashSet<Color>(Arrays.asList(new Color("빨간색"), new Color("검은색")));
		System.out.println(colorSet);
		
		colorSet.add(new Color("빨간색"));
		System.out.println(colorSet);
		
		ArrayList<Integer> datas = new ArrayList<Integer>(Arrays.asList(3, 3, 3, 2, 2, 1, 3, 2));
		HashSet<Integer> dataSet = new HashSet<Integer>(datas);
		datas = new ArrayList<Integer>(dataSet);

		System.out.println(datas);
		
		HashSet<String> bloodType = new HashSet<String>();
		bloodType.add("A");
		bloodType.add("B");
		bloodType.add("O");
		bloodType.add("AB");
		bloodType.add("AB");
		bloodType.add("A");
		bloodType.add("A");
		bloodType.add("A");
		bloodType.add("A");
		
		System.out.println(bloodType);	// 해쉬셋은 순서도없고 값도 못가져온다며. 어떻게?
		System.out.println(bloodType.toString()); // 여기들어가면 Iterator 있음
	      
	      Iterator<String> iter = bloodType.iterator();
	      
	      while(iter.hasNext()) {
	         System.out.println(iter.next());
	      }
	}
}
