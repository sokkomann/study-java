package classTest;
//우체국 택배(PostOffice)
//kg당 가격

//박스(Box)
//kg

//우체국의 택배서비스를 이용하고자 할 때
//전달한 모든 박스의 가격을 구한다.
public class ClassTask11 {
	public static void main(String[] args) {
		Box[] box = {
			new Box(9.6),
			new Box(11),
			new Box(4.8)
		};
		PostOffice post1 = new PostOffice("A","B", 3, box);
		post1.postService(box);
		System.out.print(post1.user+"는(은) ");
		System.out.print(post1.getUser+"에게 ");
		for (int i = 0; i < box.length; i++) {
//			int count = 1;
//			if(post1.box[i].boxKg == post1)
			System.out.print(post1.box[i].boxKg+"kg ");
		}
		System.out.println("총 "+post1.postAmount+"개 "+post1.totalPrice+"원이 들었다.");
	}
}
