package castingTest;

class Car {
   String brand;
   String color;
   int price;
   
   public Car() {;}

   public Car(String brand, String color, int price) {
      super();
      this.brand = brand;
      this.color = color;
      this.price = price;
   }
   
   void engineStart() {
      System.out.println("열쇠로 시동 켜기");
   }
   
   void engineStop() {
      System.out.println("열쇠로 시동 끄기");
   }
}

class SuperCar extends Car {
   String mode;			
   						
   public SuperCar() {;}
   						
   public SuperCar(String brand, String color, int price, String mode) {
      super(brand, color, price);			
      this.mode = mode;				
   }
   
   @Override														
   void engineStart() {			
      super.engineStart();	// super로 접근해서 부모클래스의 engineStart 메소드를 먼저 실행함
      System.out.println("음성으로 시동 켜기");	// 그다음 이거실행
   }
   
   void openRoop() {
      System.out.println("뚜껑 열림");
   }
   
   void closeRoop() {
      System.out.println("뚜껑 닫힘");
   }
}


public class CastingTest {
   public static void main(String[] args) {
      Car matiz = new Car("마티즈", "황금색", 300);
      SuperCar ferrari = new SuperCar("페라리", "빨간색", 75_000, "sport");
      
//      up casting
      Car noOptionFerrari = new SuperCar();	// 카타입 슈퍼카
      noOptionFerrari.engineStart();	// 카 타입으로 쓸수 있는거랑 별개로 슈퍼카임
      
//      down casting
      SuperCar fullOptionFerrari = (SuperCar) noOptionFerrari;	// 카 타입 슈퍼카를 슈퍼카 타입으로 형변환 해서(다운 캐스팅)
      fullOptionFerrari.openRoop();								// 다시 슈퍼카 타입으로 돌아옴
      
//      오류
//      SuperCar brokenFerrari = (SuperCar) new Car();
      
//      System.out.println(matiz instanceof Car);
//      System.out.println(matiz instanceof SuperCar);
//      System.out.println(ferrari instanceof Car);
//      System.out.println(ferrari instanceof SuperCar);
      System.out.println(noOptionFerrari instanceof Car);
      System.out.println(noOptionFerrari instanceof SuperCar);
      System.out.println(fullOptionFerrari instanceof Car);
      System.out.println(fullOptionFerrari instanceof SuperCar);
   }
}


















