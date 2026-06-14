package map.test;

import java.util.HashMap;

public class MapTest {
	public static void main(String[] args) {
		HashMap<String, Integer> caffe = new HashMap<String, Integer>();
		
		caffe.put("아메리카노", 4500);
		caffe.put("카페라떼", 5000);
		System.out.println(caffe);
		caffe.put("아메리카노", 4700);
		System.out.println(caffe);
		
		
		
		
	}
}
