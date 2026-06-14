package list.test;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

//class A <T> {	// 제네릭이라고 부른다. 나는 data 를 어떤 타입으로 할지 모르겠어. 프로그램 사용자가 어떤걸 입력할지 모르겠어. - 임시로 자료형 만든다
//class A <T extends Number> {	
//	
//	<T> data;
//}
public class ArrayListTest01 {
	public static void main(String[] args) {
//		<?>: 제네릭(이름이 없는)
//		객체화 시 타입을 지정하는 기법
//		자료구조를 설계할때 데이터의 타입을 미리 지정해놓을 수 없기때문에 임시로 타입을 선언한다.
//		따로 다운 캐스팅 할 필요 없으며(Object로 하면 자료형에 다들어올수 있기때문에 제한을 둘 수 없고, 다운캐스팅이 필수임), 지정할 타입에 제한을 줄 수 있다.

//		<> 안에는 반드시 클래스 자료형을 써야한다.
//		Wrapper class : 기본자료형의 클래스 자료형(Integer, Double, ...)
//		A <String> a = new A<>(); 형태로 쓰며 이렇게 하면 line8 클래스의 T 자료형이 모두 String으로 되는거임

//		ArrayList에 제네릭이 붙는 이유: ArrayList 같은 자료구조 클래스를 만든 사람: 사용자가 무슨 데이터를 담을지 나는 몰라 그니까 제네릭 쓸게
		ArrayList<Integer> datas = new ArrayList<Integer>(); 
		
//		System.out.println(datas);	// 주소값이 나올것 같지만 toString()이 재정의 되어 있어서 주소값이 아니라 배열(?)요소들이 출력된다
		datas.add(20);
		datas.add(30);
		datas.add(10);
		datas.add(50);
		datas.add(60);
		datas.add(55);
		datas.add(70);
		datas.add(40);

		System.out.println(datas); // [20] 으로 출력나옴. 왜 주소값이 안나올까. -> toString() 이 이미 재정의 된거야
		System.out.println(datas.size());

		for (int i = 0; i < datas.size(); i++) {
			System.out.println(datas.get(i));
		}
//		정렬은 어떻게 하는가?
		Collections.sort(datas); // sort 는 리턴이 없음에도 불구하고 주소값에 접근하기 때문에 배열가능
		System.out.println(datas);

//		가운데를 기준으로 좌우 바꾸기			// 내림차순이 아님. 43번에서 정렬을 했기때문에 내림차순으로 보이는 것뿐
		Collections.reverse(datas);
		System.out.println(datas);

//		요소 랜덤하게 섞기
		Collections.shuffle(datas);
		System.out.println(datas);

//		추가(삽입), 30뒤에 60을 삽입한다.
		int index = datas.indexOf(30);	// 값으로 볼수 있으니 저장공간에 담을수있어
		if (index != -1) {
			datas.add(index + 1, 60);
		}
		System.out.println(datas);

//		수정, 10을 1로 수정한다.
		if (datas.contains(10)) {
			int index2 = datas.indexOf(10);	// 값으로 볼수 있으니 저장공간에 담을수있어
			int previousElement = datas.set(index2, 1);
			System.out.println(previousElement);
			System.out.println(datas);
		}

//		삭제(값으로 삭제), 20을 삭제한다.				// 이거빼고 다 카톡에서 가져오기, 다 복습하기
		if (datas.remove(Integer.valueOf(20))) {
			System.out.println(datas);
		}

//		삭제(인덱스로 삭제), 50을 삭제한다.
		int index4 = datas.indexOf(50);	// 값으로 볼수 있으니 저장공간에 담을수있어
		if (index4 != -1) {
			int removedDate = datas.remove(index4);	// 값으로 볼수 있으니 저장공간에 담을수있어
			System.out.println(removedDate);
		}
		System.out.println(datas);
		datas.set(4, 3);
		System.out.println(datas);
	}
}
