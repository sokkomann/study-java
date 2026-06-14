package classTest;

class Test {
    int a = 10;        // 객체 멤버
    static int b = 20; // static 멤버
}

public class ClassTest03 {
	public static void main(String[] args) {
		Test t1 = new Test();
		Test t2 = new Test();

		t1.a = 100;
		System.out.println(t1.a);
		System.out.println(t2.a); // 10  (서로 다름)

		t2.b = 200;
		System.out.println(t1.b); // 200  (공유됨)
		System.out.println(t2.b); // 200  (공유됨)
	}
}
