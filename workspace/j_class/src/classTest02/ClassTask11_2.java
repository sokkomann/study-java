package classTest02;

public class ClassTask11_2 {
//  우체국 택배(PostOffice)
//  kg당 가격
  
//  박스(Box)
//  kg
	 
//  우체국의 택배서비스를 이용하고자 할 때
//  전달한 모든 박스의 가격을 구한다.
  public static void main(String[] args) {
//     화면
	 Box_2 user = null;
	 
     Box_2[] arBox = {
           new Box_2(3),
           new Box_2(8),
           new Box_2(2)
     };
     
     PostOffice_2 postOffice = new PostOffice_2();
     
     int totalPrice = postOffice.delivery(arBox);
     
     System.out.println(totalPrice);
     
     
  }
}
