package operTest;

public class OperTest04 {
	public static void main(String[] args) {
		int data = 10;
//		data = data + 1;	이렇게 적는건 귀찮고 불편해 -> 7번처럼
//		data += 1;			이것도 귀찮아 -> 8번처럼
//		data++;
		
//		System.out.println(data++);		// 출력되고 증가됨 -> 후위형
		System.out.println(++data); 	// 전위형 -> 증가하고 출력됨
									// 전위형을 쓰면 해당 라인부터 바로 적용됨. 잘 안씀
		
	}
}
