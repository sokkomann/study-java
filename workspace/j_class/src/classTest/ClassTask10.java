package classTest;

import java.util.Scanner;

//		온라인 게임 아이템 구매

//		게임샵
//		아이템이름
//		가격
//		재고

//		플레이어
//		닉네임
//		게임머니
//		할인율

public class ClassTask10 {
	public static void main(String[] args) {
		int itemPrice = 0;
		Scanner sc = new Scanner(System.in);
		System.out.println("게임 아이템 입력 ");
		String itemName = sc.next();
		System.out.println("닉네임 입력 ");
		String nickName = sc.next();
		if(itemName.equals("아바타")) {
			itemPrice = 30000;
		}else if(itemName.equals("무기")) {
			itemPrice = 50000;
		}
		
		System.out.println("얼마 있으세요 ");
		int userMoney = sc.nextInt();
		
		GameShop nexon = new GameShop(itemName, 30000, 10);
		Player user1 = new Player(nickName, 100000, 5.5);
		
		if(itemPrice <= userMoney) {
			if(nexon.itemStock > 0) {
				System.out.print("유저 "+user1.nickName+"는 ");
				System.out.println(user1.userMoney+" 재화에서");
				nexon.buyItem(user1);
				System.out.print(nexon.itemName+" ");
				System.out.println(nexon.itemStock+"개 남음");
				System.out.print(user1.userDiscount+"% 할인받고 ");
				System.out.println(user1.userMoney+"원 남음");
			}
			else
			{
				System.out.println("아이템 남은개수 없음");
			}
		}
		else {
			System.out.println("돈부족해");
		}
		
//		GameShop nexon = new GameShop("아바타", 30000, 10);
//		Player user1 = new Player("망고", 100000, 5.5);
//		
//		if(nexon.itemStock > 0) {
//			System.out.print("유저 "+user1.nickName+"는 ");
//			System.out.println(user1.userMoney+" 재화에서");
//			nexon.buyItem(user1);
//			System.out.print(nexon.itemName+" ");
//			System.out.println(nexon.itemStock+"개 남음");
//			System.out.print(user1.userDiscount+"% 할인받고 ");
//			System.out.println(user1.userMoney+"원 남음");
//		}
//		else
//		{
//			System.out.println("아이템 남은개수 없음");
//		}
		GameShop nexon1 = new GameShop("아바타", 30000, 10);
		Player[] arUser = {
			new Player("망고",100000, 9.5),
			new Player("통참깨",500000, 19.5),
			new Player("심술",70000, 6)
		};
		
		
		

	}
}
